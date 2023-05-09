package br.jus.pdpj.previdenciario;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.configuration.annotation.DefaultBatchConfigurer;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.JpaTransactionManager;

import br.jus.pdpj.previdenciario.services.DossieMedicoService;
import br.jus.pdpj.previdenciario.services.DossiePrevidenciarioService;

@EnableBatchProcessing
@EnableDiscoveryClient(autoRegister = false)
@SpringBootApplication
public class PrevJudProcessDossieBatchApplication extends DefaultBatchConfigurer {

	private static final Logger logger = LoggerFactory.getLogger(PrevJudProcessDossieBatchApplication.class);
	
	@Autowired
	private JobBuilderFactory jobBuilderFactory;

	@Autowired
	private StepBuilderFactory stepBuilderFactory;

	@Autowired
	private DossieMedicoService dossieMedicoService;
	
	@Autowired
	private DossiePrevidenciarioService dossiePrevidenciarioService;

	@Autowired
	private DataSource dataSource;

	public static void main(String[] args) throws JobExecutionAlreadyRunningException, JobRestartException,
			JobInstanceAlreadyCompleteException, JobParametersInvalidException {

		ConfigurableApplicationContext ctx = SpringApplication.run(PrevJudProcessDossieBatchApplication.class, args);

		JobLauncher jobLauncher = ctx.getBean(JobLauncher.class);
		
		JobParameters jobParameters = new JobParametersBuilder().toJobParameters();

		jobLauncher.run(ctx.getBean("process", Job.class), jobParameters);
		
		System.exit(SpringApplication.exit(ctx));
	}

	@Bean("process")
	public Job jobDossierRequest() {
		return this.jobBuilderFactory.get("medicalFile")
				.start(stepProcessMedicalFile())
				.next(stepProcessSocialSecurity())
				.build();
	}
		
	@Bean
	public Step stepProcessMedicalFile() {
		return stepBuilderFactory.get("stepProcessMedicalFile").tasklet(new Tasklet() {
			@Override
			public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
				try {
					dossieMedicoService.process();
				} catch (Exception e) {
					logger.error(e.getMessage(), e);
				}
				return RepeatStatus.FINISHED;
			}
		}).build();
	}
	
	@Bean
	public Step stepProcessSocialSecurity() {
		return stepBuilderFactory.get("stepProcessSocialSecurity").tasklet(new Tasklet() {
			@Override
			public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
				try {
					dossiePrevidenciarioService.process();
				} catch (Exception e) {
					logger.error(e.getMessage(), e);
				}
				return RepeatStatus.FINISHED;
			}
		}).build();
	}

	@Override
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Bean
	@Primary
	public JpaTransactionManager jpaTransactionManager() {
		final JpaTransactionManager tm = new JpaTransactionManager();
		tm.setDataSource(dataSource);
		return tm;
	}

}
