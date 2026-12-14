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
import java.util.UUID;

/**
 * The Build of the commit a run pushed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunTimelineBuild {
    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("queued_at")
    private OffsetDateTime queuedAt;

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("status")
    private BuildStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunTimelineBuild() {}

    private RunTimelineBuild(Builder builder) {
        this.finishedAt = builder.finishedAt;
        this.id = builder.id;
        this.queuedAt = builder.queuedAt;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunTimelineBuild}.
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
        builder.id = id;
        builder.queuedAt = queuedAt;
        builder.startedAt = startedAt;
        builder.status = status;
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Queued: <code>started_at</code> is when a runner took it.
     *
     * @return the value, never null
     */
    public OffsetDateTime queuedAt() {
        return Utils.required(queuedAt, "queued_at");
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
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public BuildStatus status() {
        return Utils.required(status, "status");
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
        RunTimelineBuild that = (RunTimelineBuild) o;
        return Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(queuedAt, that.queuedAt)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(finishedAt, id, queuedAt, startedAt, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunTimelineBuild{"
                + "finishedAt="
                + finishedAt
                + ", id="
                + id
                + ", queuedAt="
                + queuedAt
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunTimelineBuild}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID id;
        private OffsetDateTime queuedAt;
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private BuildStatus status;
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Queued: <code>started_at</code> is when a runner took it.
         *
         * @param queuedAt the value
         * @return this builder
         */
        public Builder queuedAt(OffsetDateTime queuedAt) {
            this.queuedAt = queuedAt;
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
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(BuildStatus status) {
            this.status = status;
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
         * The {@code RunTimelineBuild}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunTimelineBuild build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(queuedAt, "queued_at");
            Utils.checkRequired(status, "status");
            return new RunTimelineBuild(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunTimelineBuild}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunTimelineBuild fromJson(String json) {
        return Utils.parse(json, RunTimelineBuild.class);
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
