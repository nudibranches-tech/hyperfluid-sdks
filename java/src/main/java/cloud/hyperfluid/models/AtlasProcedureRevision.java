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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AtlasProcedureRevision {
    @JsonProperty("actor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> actorId = JsonField.missing();

    @JsonProperty("content")
    private AtlasSaveEntry content;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("revision")
    private Long revision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasProcedureRevision() {}

    private AtlasProcedureRevision(Builder builder) {
        this.actorId = builder.actorId;
        this.content = builder.content;
        this.createdAt = builder.createdAt;
        this.revision = builder.revision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasProcedureRevision}.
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
        builder.actorId = actorId;
        builder.content = content;
        builder.createdAt = createdAt;
        builder.revision = revision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code actor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> actorId() {
        return actorId.asOptional();
    }

    /**
     * The {@code content} property.
     *
     * @return the value, never null
     */
    public AtlasSaveEntry content() {
        return Utils.required(content, "content");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, never null
     */
    public Long revision() {
        return Utils.required(revision, "revision");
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
        AtlasProcedureRevision that = (AtlasProcedureRevision) o;
        return Objects.equals(actorId, that.actorId)
                && Objects.equals(content, that.content)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(revision, that.revision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actorId, content, createdAt, revision, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasProcedureRevision{"
                + "actorId="
                + actorId
                + ", content="
                + content
                + ", createdAt="
                + createdAt
                + ", revision="
                + revision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasProcedureRevision}. */
    public static final class Builder {
        private JsonField<UUID> actorId = JsonField.missing();
        private AtlasSaveEntry content;
        private OffsetDateTime createdAt;
        private Long revision;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code actor_id} property.
         *
         * @param actorId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actorId(UUID actorId) {
            this.actorId = JsonField.ofNullable(actorId);
            return this;
        }

        /**
         * The {@code content} property.
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(AtlasSaveEntry content) {
            this.content = content;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Long revision) {
            this.revision = revision;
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
         * The {@code AtlasProcedureRevision}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasProcedureRevision build() {
            Utils.checkRequired(content, "content");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(revision, "revision");
            return new AtlasProcedureRevision(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasProcedureRevision}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasProcedureRevision fromJson(String json) {
        return Utils.parse(json, AtlasProcedureRevision.class);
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
