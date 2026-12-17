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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The settings of an existing pipeline, rebuilt from its stored definition for an edit form.
 * Credentials come back as secret references only: a key stored inline is never returned, its field
 * is listed in <code>literal_credentials</code> instead and an edit that leaves it blank keeps it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PipelineEditableConfig {
    @JsonProperty("config")
    private UpdatePipelineConfigRequest config;

    @JsonProperty("limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PipelineEditLimit> limit = JsonField.missing();

    @JsonProperty("literal_credentials")
    private List<String> literalCredentials;

    @JsonProperty("max_duration_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxDurationMinutes = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("pipeline_id")
    private UUID pipelineId;

    @JsonProperty("pipeline_type")
    private PipelineType pipelineType;

    @JsonProperty("schedule")
    private String schedule;

    @JsonProperty("scope")
    private PipelineEditScope scope;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineEditableConfig() {}

    private PipelineEditableConfig(Builder builder) {
        this.config = builder.config;
        this.limit = builder.limit;
        this.literalCredentials = Utils.copyList(builder.literalCredentials);
        this.maxDurationMinutes = builder.maxDurationMinutes;
        this.name = builder.name;
        this.pipelineId = builder.pipelineId;
        this.pipelineType = builder.pipelineType;
        this.schedule = builder.schedule;
        this.scope = builder.scope;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineEditableConfig}.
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
        builder.config = config;
        builder.limit = limit;
        builder.literalCredentials = Utils.mutableList(literalCredentials);
        builder.maxDurationMinutes = maxDurationMinutes;
        builder.name = name;
        builder.pipelineId = pipelineId;
        builder.pipelineType = pipelineType;
        builder.schedule = schedule;
        builder.scope = scope;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code config} property.
     *
     * @return the value, never null
     */
    public UpdatePipelineConfigRequest config() {
        return Utils.required(config, "config");
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PipelineEditLimit> limit() {
        return limit.asOptional();
    }

    /**
     * Dotted paths of the credentials stored inline, e.g. <code>classification.api_key</code>.
     *
     * @return the value, never null
     */
    public List<String> literalCredentials() {
        return Utils.required(literalCredentials, "literal_credentials");
    }

    /**
     * The {@code max_duration_minutes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxDurationMinutes() {
        return maxDurationMinutes.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code pipeline_id} property.
     *
     * @return the value, never null
     */
    public UUID pipelineId() {
        return Utils.required(pipelineId, "pipeline_id");
    }

    /**
     * The {@code pipeline_type} property.
     *
     * @return the value, never null
     */
    public PipelineType pipelineType() {
        return Utils.required(pipelineType, "pipeline_type");
    }

    /**
     * Current cron expression or <code>"one_off"</code>.
     *
     * @return the value, never null
     */
    public String schedule() {
        return Utils.required(schedule, "schedule");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public PipelineEditScope scope() {
        return Utils.required(scope, "scope");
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
        PipelineEditableConfig that = (PipelineEditableConfig) o;
        return Objects.equals(config, that.config)
                && Objects.equals(limit, that.limit)
                && Objects.equals(literalCredentials, that.literalCredentials)
                && Objects.equals(maxDurationMinutes, that.maxDurationMinutes)
                && Objects.equals(name, that.name)
                && Objects.equals(pipelineId, that.pipelineId)
                && Objects.equals(pipelineType, that.pipelineType)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(scope, that.scope)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                limit,
                literalCredentials,
                maxDurationMinutes,
                name,
                pipelineId,
                pipelineType,
                schedule,
                scope,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineEditableConfig{"
                + "config="
                + config
                + ", limit="
                + limit
                + ", literalCredentials="
                + literalCredentials
                + ", maxDurationMinutes="
                + maxDurationMinutes
                + ", name="
                + name
                + ", pipelineId="
                + pipelineId
                + ", pipelineType="
                + pipelineType
                + ", schedule="
                + schedule
                + ", scope="
                + scope
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelineEditableConfig}. */
    public static final class Builder {
        private UpdatePipelineConfigRequest config;
        private JsonField<PipelineEditLimit> limit = JsonField.missing();
        private List<String> literalCredentials;
        private JsonField<Integer> maxDurationMinutes = JsonField.missing();
        private String name;
        private UUID pipelineId;
        private PipelineType pipelineType;
        private String schedule;
        private PipelineEditScope scope;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code config} property.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(UpdatePipelineConfigRequest config) {
            this.config = config;
            return this;
        }

        /**
         * The {@code limit} property.
         *
         * @param limit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limit(PipelineEditLimit limit) {
            this.limit = JsonField.ofNullable(limit);
            return this;
        }

        /**
         * Dotted paths of the credentials stored inline, e.g. <code>classification.api_key</code>.
         *
         * @param literalCredentials the value
         * @return this builder
         */
        public Builder literalCredentials(List<String> literalCredentials) {
            this.literalCredentials = Utils.mutableList(literalCredentials);
            return this;
        }

        /**
         * Adds an item to {@code literal_credentials}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLiteralCredentialsItem(String item) {
            if (this.literalCredentials == null) {
                this.literalCredentials = new ArrayList<>();
            }
            this.literalCredentials.add(item);
            return this;
        }

        /**
         * The {@code max_duration_minutes} property.
         *
         * @param maxDurationMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxDurationMinutes(Integer maxDurationMinutes) {
            this.maxDurationMinutes = JsonField.ofNullable(maxDurationMinutes);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code pipeline_id} property.
         *
         * @param pipelineId the value
         * @return this builder
         */
        public Builder pipelineId(UUID pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * The {@code pipeline_type} property.
         *
         * @param pipelineType the value
         * @return this builder
         */
        public Builder pipelineType(PipelineType pipelineType) {
            this.pipelineType = pipelineType;
            return this;
        }

        /**
         * Current cron expression or <code>"one_off"</code>.
         *
         * @param schedule the value
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(PipelineEditScope scope) {
            this.scope = scope;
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
         * The {@code PipelineEditableConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineEditableConfig build() {
            Utils.checkRequired(config, "config");
            Utils.checkRequired(literalCredentials, "literal_credentials");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(pipelineId, "pipeline_id");
            Utils.checkRequired(pipelineType, "pipeline_type");
            Utils.checkRequired(schedule, "schedule");
            Utils.checkRequired(scope, "scope");
            return new PipelineEditableConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineEditableConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineEditableConfig fromJson(String json) {
        return Utils.parse(json, PipelineEditableConfig.class);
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
