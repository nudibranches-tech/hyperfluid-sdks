// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Body to set an org's per-org logs retention (ADR-0020 query-time visibility clamp). <code>null
 * </code> clears the clamp (the org sees the full global window); a value must be within <code>
 * 1..=30</code> days.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetOrganizationLogsRetentionRequestBody {
    @JsonProperty("logs_retention_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> logsRetentionDays = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetOrganizationLogsRetentionRequestBody() {}

    private SetOrganizationLogsRetentionRequestBody(Builder builder) {
        this.logsRetentionDays = builder.logsRetentionDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetOrganizationLogsRetentionRequestBody}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.logsRetentionDays = logsRetentionDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code logs_retention_days} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> logsRetentionDays() {
        return logsRetentionDays.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SetOrganizationLogsRetentionRequestBody that = (SetOrganizationLogsRetentionRequestBody) o;
        return Objects.equals(logsRetentionDays, that.logsRetentionDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(logsRetentionDays, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetOrganizationLogsRetentionRequestBody{"
                + "logsRetentionDays="
                + logsRetentionDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetOrganizationLogsRetentionRequestBody}. */
    public static final class Builder {
        private JsonField<Integer> logsRetentionDays = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code logs_retention_days} property.
         *
         * @param logsRetentionDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logsRetentionDays(Integer logsRetentionDays) {
            this.logsRetentionDays = JsonField.ofNullable(logsRetentionDays);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code SetOrganizationLogsRetentionRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetOrganizationLogsRetentionRequestBody build() {
            return new SetOrganizationLogsRetentionRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetOrganizationLogsRetentionRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetOrganizationLogsRetentionRequestBody fromJson(String json) {
        return Utils.parse(json, SetOrganizationLogsRetentionRequestBody.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
