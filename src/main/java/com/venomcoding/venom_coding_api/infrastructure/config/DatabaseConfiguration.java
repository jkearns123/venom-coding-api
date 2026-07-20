package com.venomcoding.venom_coding_api.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories({"com.venomcoding.venom_coding_api.user.repository", "com.venomcoding.venom_coding_api.curatedpetmedication.repository", "com.venomcoding.venom_coding_api.committeemember.repository", "com.venomcoding.venom_coding_api.coding.repository", "com.venomcoding.venom_coding_api.accessrequest.repository", "com.venomcoding.venom_coding_api.fileasset.repository", "com.venomcoding.venom_coding_api.suggestion.repository", "com.venomcoding.venom_coding_api.coding.approval.repository", "com.venomcoding.venom_coding_api.messaging.repository", "com.venomcoding.venom_coding_api.report.repository"})
@EnableTransactionManagement
@EnableJpaAuditing
public class DatabaseConfiguration {
}
