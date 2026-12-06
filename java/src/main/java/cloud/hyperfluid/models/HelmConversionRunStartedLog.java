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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionRunStartedLog {
    @JsonProperty("clone_secret_id")
    private UUID cloneSecretId;

    @JsonProperty("deliver")
    private Boolean deliver;

    @JsonProperty("engine")
    private String engine;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("inference_key_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> inferenceKeySecretId = JsonField.missing();

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("write_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> writeSecretId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionRunStartedLog() {}

    private HelmConversionRunStartedLog(Builder builder) {
        this.cloneSecretId = builder.cloneSecretId;
        this.deliver = builder.deliver;
        this.engine = builder.engine;
        this.harborId = builder.harborId;
        this.inferenceKeySecretId = builder.inferenceKeySecretId;
        this.repositoryId = builder.repositoryId;
        this.runId = builder.runId;
        this.writeSecretId = builder.writeSecretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionRunStartedLog}.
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
        builder.cloneSecretId = cloneSecretId;
        builder.deliver = deliver;
        builder.engine = engine;
        builder.harborId = harborId;
        builder.inferenceKeySecretId = inferenceKeySecretId;
        builder.repositoryId = repositoryId;
        builder.runId = runId;
        builder.writeSecretId = writeSecretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code clone_secret_id} property.
     *
     * @return the value, never null
     */
    public UUID cloneSecretId() {
        return Utils.required(cloneSecretId, "clone_secret_id");
    }

    /**
     * The {@code deliver} property.
     *
     * @return the value, never null
     */
    public Boolean deliver() {
        return Utils.required(deliver, "deliver");
    }

    /**
     * <code>openCode</code> (<code>claudeCode</code> in entries written before it was retired).
     *
     * @return the value, never null
     */
    public String engine() {
        return Utils.required(engine, "engine");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * Absent for a run on a model of the organization's gateway, which holds no key.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> inferenceKeySecretId() {
        return inferenceKeySecretId.asOptional();
    }

    /**
     * The {@code repository_id} property.
     *
     * @return the value, never null
     */
    public UUID repositoryId() {
        return Utils.required(repositoryId, "repository_id");
    }

    /**
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
    }

    /**
     * The {@code write_secret_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> writeSecretId() {
        return writeSecretId.asOptional();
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
        HelmConversionRunStartedLog that = (HelmConversionRunStartedLog) o;
        return Objects.equals(cloneSecretId, that.cloneSecretId)
                && Objects.equals(deliver, that.deliver)
                && Objects.equals(engine, that.engine)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(inferenceKeySecretId, that.inferenceKeySecretId)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(runId, that.runId)
                && Objects.equals(writeSecretId, that.writeSecretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cloneSecretId,
                deliver,
                engine,
                harborId,
                inferenceKeySecretId,
                repositoryId,
                runId,
                writeSecretId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionRunStartedLog{"
                + "cloneSecretId="
                + cloneSecretId
                + ", deliver="
                + deliver
                + ", engine="
                + engine
                + ", harborId="
                + harborId
                + ", inferenceKeySecretId="
                + inferenceKeySecretId
                + ", repositoryId="
                + repositoryId
                + ", runId="
                + runId
                + ", writeSecretId="
                + writeSecretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionRunStartedLog}. */
    public static final class Builder {
        private UUID cloneSecretId;
        private Boolean deliver;
        private String engine;
        private UUID harborId;
        private JsonField<UUID> inferenceKeySecretId = JsonField.missing();
        private UUID repositoryId;
        private UUID runId;
        private JsonField<UUID> writeSecretId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code clone_secret_id} property.
         *
         * @param cloneSecretId the value
         * @return this builder
         */
        public Builder cloneSecretId(UUID cloneSecretId) {
            this.cloneSecretId = cloneSecretId;
            return this;
        }

        /**
         * The {@code deliver} property.
         *
         * @param deliver the value
         * @return this builder
         */
        public Builder deliver(Boolean deliver) {
            this.deliver = deliver;
            return this;
        }

        /**
         * <code>openCode</code> (<code>claudeCode</code> in entries written before it was retired).
         *
         * @param engine the value
         * @return this builder
         */
        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * Absent for a run on a model of the organization's gateway, which holds no key.
         *
         * @param inferenceKeySecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceKeySecretId(UUID inferenceKeySecretId) {
            this.inferenceKeySecretId = JsonField.ofNullable(inferenceKeySecretId);
            return this;
        }

        /**
         * The {@code repository_id} property.
         *
         * @param repositoryId the value
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
            return this;
        }

        /**
         * The {@code run_id} property.
         *
         * @param runId the value
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
            return this;
        }

        /**
         * The {@code write_secret_id} property.
         *
         * @param writeSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder writeSecretId(UUID writeSecretId) {
            this.writeSecretId = JsonField.ofNullable(writeSecretId);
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
         * The {@code HelmConversionRunStartedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionRunStartedLog build() {
            Utils.checkRequired(cloneSecretId, "clone_secret_id");
            Utils.checkRequired(deliver, "deliver");
            Utils.checkRequired(engine, "engine");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(runId, "run_id");
            return new HelmConversionRunStartedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionRunStartedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionRunStartedLog fromJson(String json) {
        return Utils.parse(json, HelmConversionRunStartedLog.class);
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
