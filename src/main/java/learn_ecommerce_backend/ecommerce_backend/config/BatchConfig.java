package learn_ecommerce_backend.ecommerce_backend.config;

import learn_ecommerce_backend.ecommerce_backend.entity.Product;
import learn_ecommerce_backend.ecommerce_backend.repository.ProductRepositry;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    @Bean
    public Job jobBean(JobRepository jobRepository,
                       JobCompletionNotificationImpl listner,
                       Step steps) {
        return new JobBuilder("job_test", jobRepository)
                .listener(listner)
                .start(steps)
                .build();
    }


    @Bean
    public Step steps(JobRepository jobRepository, PlatformTransactionManager transactionManager,
                      ItemReader<Product> reader, ItemProcessor<Product, Product> processor,
                      ItemWriter<Product> writer){

        return new StepBuilder("jobStep", jobRepository)
                .<Product, Product>chunk(5, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }



    @Bean
    public FlatFileItemReader<Product> reader(){
        return new FlatFileItemReaderBuilder<Product>()
                .name("reader")
                .resource(new ClassPathResource("data.csv"))
                .delimited()
                .names("id","description","name","price","stock")
                .targetType(Product.class)
                .linesToSkip(1)
                .build();
    }

    @Bean
    public ItemProcessor<Product, Product> itemProcessor(){
        return new CustomeItemProcessor();
    }


    @Bean
    public ItemWriter<Product> itemWriter(ProductRepositry repository) {
        return repository::saveAll;
    }
}
