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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdOperationInfo {
    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("phase")
    private ArgocdOperationPhase phase;

    @JsonProperty("resources_done")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> resourcesDone = JsonField.missing();

    @JsonProperty("resources_total")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> resourcesTotal = JsonField.missing();

    @JsonProperty("revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revision = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdOperationInfo() {}

    private ArgocdOperationInfo(Builder builder) {
        this.finishedAt = builder.finishedAt;
        this.message = builder.message;
        this.phase = builder.phase;
        this.resourcesDone = builder.resourcesDone;
        this.resourcesTotal = builder.resourcesTotal;
        this.revision = builder.revision;
        this.startedAt = builder.startedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdOperationInfo}.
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
        builder.finishedAt = finishedAt;
        builder.message = message;
        builder.phase = phase;
        builder.resourcesDone = resourcesDone;
        builder.resourcesTotal = resourcesTotal;
        builder.revision = revision;
        builder.startedAt = startedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code finished_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> finishedAt() {
        return finishedAt.asOptional();
    }

    /**
     * Argo CD's text, sanitized.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public ArgocdOperationPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code resources_done} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> resourcesDone() {
        return resourcesDone.asOptional();
    }

    /**
     * The {@code resources_total} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> resourcesTotal() {
        return resourcesTotal.asOptional();
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revision() {
        return revision.asOptional();
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> startedAt() {
        return startedAt.asOptional();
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
        ArgocdOperationInfo that = (ArgocdOperationInfo) o;
        return Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(message, that.message)
                && Objects.equals(phase, that.phase)
                && Objects.equals(resourcesDone, that.resourcesDone)
                && Objects.equals(resourcesTotal, that.resourcesTotal)
                && Objects.equals(revision, that.revision)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                finishedAt,
                message,
                phase,
                resourcesDone,
                resourcesTotal,
                revision,
                startedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdOperationInfo{"
                + "finishedAt="
                + finishedAt
                + ", message="
                + message
                + ", phase="
                + phase
                + ", resourcesDone="
                + resourcesDone
                + ", resourcesTotal="
                + resourcesTotal
                + ", revision="
                + revision
                + ", startedAt="
                + startedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdOperationInfo}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private ArgocdOperationPhase phase;
        private JsonField<Integer> resourcesDone = JsonField.missing();
        private JsonField<Integer> resourcesTotal = JsonField.missing();
        private JsonField<String> revision = JsonField.missing();
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code finished_at} property.
         *
         * @param finishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = JsonField.ofNullable(finishedAt);
            return this;
        }

        /**
         * Argo CD's text, sanitized.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(ArgocdOperationPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code resources_done} property.
         *
         * @param resourcesDone the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourcesDone(Integer resourcesDone) {
            this.resourcesDone = JsonField.ofNullable(resourcesDone);
            return this;
        }

        /**
         * The {@code resources_total} property.
         *
         * @param resourcesTotal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourcesTotal(Integer resourcesTotal) {
            this.resourcesTotal = JsonField.ofNullable(resourcesTotal);
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revision(String revision) {
            this.revision = JsonField.ofNullable(revision);
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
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
         * The {@code ArgocdOperationInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdOperationInfo build() {
            Utils.checkRequired(phase, "phase");
            return new ArgocdOperationInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdOperationInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdOperationInfo fromJson(String json) {
        return Utils.parse(json, ArgocdOperationInfo.class);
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
