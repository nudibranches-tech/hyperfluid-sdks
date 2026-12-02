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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionPullRequestsConsentLog {
    @JsonProperty("allow")
    private Boolean allow;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("repository_id")
    private UUID repositoryId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionPullRequestsConsentLog() {}

    private HelmConversionPullRequestsConsentLog(Builder builder) {
        this.allow = builder.allow;
        this.harborId = builder.harborId;
        this.repositoryId = builder.repositoryId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionPullRequestsConsentLog}.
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
        builder.allow = allow;
        builder.harborId = harborId;
        builder.repositoryId = repositoryId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code allow} property.
     *
     * @return the value, never null
     */
    public Boolean allow() {
        return Utils.required(allow, "allow");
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
     * The {@code repository_id} property.
     *
     * @return the value, never null
     */
    public UUID repositoryId() {
        return Utils.required(repositoryId, "repository_id");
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
        HelmConversionPullRequestsConsentLog that = (HelmConversionPullRequestsConsentLog) o;
        return Objects.equals(allow, that.allow)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allow, harborId, repositoryId, additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionPullRequestsConsentLog{"
                + "allow="
                + allow
                + ", harborId="
                + harborId
                + ", repositoryId="
                + repositoryId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionPullRequestsConsentLog}. */
    public static final class Builder {
        private Boolean allow;
        private UUID harborId;
        private UUID repositoryId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code allow} property.
         *
         * @param allow the value
         * @return this builder
         */
        public Builder allow(Boolean allow) {
            this.allow = allow;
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
         * The {@code HelmConversionPullRequestsConsentLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionPullRequestsConsentLog build() {
            Utils.checkRequired(allow, "allow");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(repositoryId, "repository_id");
            return new HelmConversionPullRequestsConsentLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionPullRequestsConsentLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionPullRequestsConsentLog fromJson(String json) {
        return Utils.parse(json, HelmConversionPullRequestsConsentLog.class);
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
