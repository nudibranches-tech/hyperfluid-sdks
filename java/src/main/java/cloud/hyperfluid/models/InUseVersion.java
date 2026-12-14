// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * The version Production runs, as the rules compared against it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InUseVersion {
    @JsonProperty("commit_sha")
    private String commitSha;

    @JsonProperty("facts")
    private VersionFacts facts;

    @JsonProperty("release_id")
    private UUID releaseId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InUseVersion() {}

    private InUseVersion(Builder builder) {
        this.commitSha = builder.commitSha;
        this.facts = builder.facts;
        this.releaseId = builder.releaseId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InUseVersion}.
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
        builder.commitSha = commitSha;
        builder.facts = facts;
        builder.releaseId = releaseId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code facts} property.
     *
     * @return the value, never null
     */
    public VersionFacts facts() {
        return Utils.required(facts, "facts");
    }

    /**
     * The {@code release_id} property.
     *
     * @return the value, never null
     */
    public UUID releaseId() {
        return Utils.required(releaseId, "release_id");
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
        InUseVersion that = (InUseVersion) o;
        return Objects.equals(commitSha, that.commitSha)
                && Objects.equals(facts, that.facts)
                && Objects.equals(releaseId, that.releaseId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(commitSha, facts, releaseId, additionalProperties);
    }

    @Override
    public String toString() {
        return "InUseVersion{"
                + "commitSha="
                + commitSha
                + ", facts="
                + facts
                + ", releaseId="
                + releaseId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InUseVersion}. */
    public static final class Builder {
        private String commitSha;
        private VersionFacts facts;
        private UUID releaseId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code facts} property.
         *
         * @param facts the value
         * @return this builder
         */
        public Builder facts(VersionFacts facts) {
            this.facts = facts;
            return this;
        }

        /**
         * The {@code release_id} property.
         *
         * @param releaseId the value
         * @return this builder
         */
        public Builder releaseId(UUID releaseId) {
            this.releaseId = releaseId;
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
         * The {@code InUseVersion}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InUseVersion build() {
            Utils.checkRequired(commitSha, "commit_sha");
            Utils.checkRequired(facts, "facts");
            Utils.checkRequired(releaseId, "release_id");
            return new InUseVersion(this);
        }
    }

    /**
     * Parse {@code json} as {@code InUseVersion}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InUseVersion fromJson(String json) {
        return Utils.parse(json, InUseVersion.class);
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
