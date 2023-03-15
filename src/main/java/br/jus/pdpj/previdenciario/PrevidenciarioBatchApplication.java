package br.jus.pdpj.previdenciario;

import javax.sql.DataSource;

import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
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
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.JpaTransactionManager;

import br.jus.pdpj.previdenciario.services.TarefasAgendadas;

@EnableBatchProcessing
@SpringBootApplication
public class PrevidenciarioBatchApplication extends DefaultBatchConfigurer {

	@Autowired
	private JobBuilderFactory jobBuilderFactory;

	@Autowired
	private StepBuilderFactory stepBuilderFactory;

	@Autowired
	private TarefasAgendadas tarefasAgendadas;

	public static void main(String[] args) throws JobExecutionAlreadyRunningException, JobRestartException,
			JobInstanceAlreadyCompleteException, JobParametersInvalidException {

		ConfigurableApplicationContext ctx = SpringApplication.run(PrevidenciarioBatchApplication.class, args);

		JobLauncher jobLauncher = ctx.getBean(JobLauncher.class);
		Job job = ctx.getBean("tarefas", Job.class);
		JobParameters jobParameters = new JobParametersBuilder().toJobParameters();

		JobExecution jobExecution = jobLauncher.run(job, jobParameters);
		BatchStatus batchStatus = jobExecution.getStatus();
		System.out.println("Batch Status -> " + batchStatus.getBatchStatus());
		System.exit(SpringApplication.exit(ctx));
	}

	@Bean("tarefas")	
	public Job job() {
		return this.jobBuilderFactory.get("tarefas").start(stepIniciarProcessoDeRegistro())
				.next(stepIniciarProcessoDownloadSentencas()).next(stepIniciarProcessoAtualizacaoServicosAtivos())
				.build();
	}

	@Bean
	public Step stepIniciarProcessoDeRegistro() {
		return stepBuilderFactory.get("stepIniciarProcessoDeRegistro").tasklet(new Tasklet() {
			@Override
			public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
				try {
					tarefasAgendadas.iniciarProcessoDeRegistro();
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				return RepeatStatus.FINISHED;
			}
		}).build();
	}

	@Bean
	public Step stepIniciarProcessoDownloadSentencas() {
		return stepBuilderFactory.get("stepIniciarProcessoDownloadSentencas").tasklet(new Tasklet() {
			@Override
			public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
				try {
					tarefasAgendadas.iniciarProcessoDownloadSentencas();
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				return RepeatStatus.FINISHED;
			}
		}).build();
	}

	@Bean
	public Step stepIniciarProcessoAtualizacaoServicosAtivos() {
		return stepBuilderFactory.get("stepIniciarProcessoAtualizacaoServicosAtivos").tasklet(new Tasklet() {
			@Override
			public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
				try {
					tarefasAgendadas.iniciarProcessoAtualizacaoServicosAtivos();
				} catch (Exception e) {					
					e.printStackTrace();
				}
				return RepeatStatus.FINISHED;
			}
		}).build();
	}
	
	 @Autowired
     private DataSource dataSource;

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

//	@Override
//	@Autowired
//	public void setDataSource(@Qualifier("batchDataSource") DataSource batchDataSource) {
//		super.setDataSource(batchDataSource);
//	}
//
//	@Bean
//	public BatchDataSourceInitializer batchDataSourceInitializer(
//			@Qualifier("batchDataSource") DataSource batchDataSource, ResourceLoader resourceLoader) {
//		return new BatchDataSourceInitializer(batchDataSource, resourceLoader, new BatchProperties());
//	}

}
