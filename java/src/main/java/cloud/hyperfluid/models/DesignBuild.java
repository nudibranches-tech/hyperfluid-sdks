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
 * The Build a design is read from, as its origin chip names it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignBuild {
    @JsonProperty("change_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> changeId = JsonField.missing();

    @JsonProperty("commit_sha")
    private String commitSha;

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("status")
    private BuildStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignBuild() {}

    private DesignBuild(Builder builder) {
        this.changeId = builder.changeId;
        this.commitSha = builder.commitSha;
        this.finishedAt = builder.finishedAt;
        this.id = builder.id;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignBuild}.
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
        builder.changeId = changeId;
        builder.commitSha = commitSha;
        builder.finishedAt = finishedAt;
        builder.id = id;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Change it built, where its tests and log are read; none for a Build of <code>main</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> changeId() {
        return changeId.asOptional();
    }

    /**
     * The {@code commit_sha} property.
     *
     * @return the value, never null
     */
    public String commitSha() {
        return Utils.required(commitSha, "commit_sha");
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
        DesignBuild that = (DesignBuild) o;
        return Objects.equals(changeId, that.changeId)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(changeId, commitSha, finishedAt, id, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignBuild{"
                + "changeId="
                + changeId
                + ", commitSha="
                + commitSha
                + ", finishedAt="
                + finishedAt
                + ", id="
                + id
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignBuild}. */
    public static final class Builder {
        private JsonField<UUID> changeId = JsonField.missing();
        private String commitSha;
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID id;
        private BuildStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Change it built, where its tests and log are read; none for a Build of <code>main
         * </code>.
         *
         * @param changeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = JsonField.ofNullable(changeId);
            return this;
        }

        /**
         * The {@code commit_sha} property.
         *
         * @param commitSha the value
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = commitSha;
            return this;
        }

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
         * The {@code DesignBuild}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignBuild build() {
            Utils.checkRequired(commitSha, "commit_sha");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(status, "status");
            return new DesignBuild(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignBuild}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignBuild fromJson(String json) {
        return Utils.parse(json, DesignBuild.class);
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
