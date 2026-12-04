package com.epam.reportportal.extension.slack.info.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.epam.reportportal.base.infrastructure.persistence.entity.integration.IntegrationType;
import com.epam.reportportal.base.infrastructure.persistence.entity.integration.IntegrationTypeDetails;
import com.epam.reportportal.extension.slack.event.launch.SlackLaunchFinishEventListener;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PluginInfoProviderImplTest {

  @Test
  @DisplayName("Should publish the rule type the launch finish listener filters on")
  void provideWhenCalledShouldPublishRuleTypeOfLaunchFinishListener() {
    // Given
    Map<String, Object> details = new HashMap<>();
    details.put("binaryData", Map.of());
    var integrationDetails = new IntegrationTypeDetails();
    integrationDetails.setDetails(details);
    var integrationType = new IntegrationType();
    integrationType.setDetails(integrationDetails);
    var provider = new PluginInfoProviderImpl("unused", "unused");

    // When
    var result = provider.provide(integrationType);

    // Then
    assertEquals(
        SlackLaunchFinishEventListener.PLUGIN_NOTIFICATION_TYPE,
        result.getDetails().getDetails().get("ruleType"));
  }
}
