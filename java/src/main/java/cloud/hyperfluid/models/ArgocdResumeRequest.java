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
import java.util.Optional;

/**
 * Turns auto-sync back on.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdResumeRequest {
    @JsonProperty("restore_original_revision")
    private Boolean restoreOriginalRevision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdResumeRequest() {}

    private ArgocdResumeRequest(Builder builder) {
        this.restoreOriginalRevision = builder.restoreOriginalRevision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdResumeRequest}.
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
        builder.restoreOriginalRevision = restoreOriginalRevision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Also put back the revision Hyperfluid replaced, in the same change. Refused when Hyperfluid
     * holds no revision change on the application, or when the application tracks something
     * Hyperfluid did not write.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> restoreOriginalRevision() {
        return Optional.ofNullable(restoreOriginalRevision);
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
        ArgocdResumeRequest that = (ArgocdResumeRequest) o;
        return Objects.equals(restoreOriginalRevision, that.restoreOriginalRevision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(restoreOriginalRevision, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdResumeRequest{"
                + "restoreOriginalRevision="
                + restoreOriginalRevision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdResumeRequest}. */
    public static final class Builder {
        private Boolean restoreOriginalRevision;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Also put back the revision Hyperfluid replaced, in the same change. Refused when
         * Hyperfluid holds no revision change on the application, or when the application tracks
         * something Hyperfluid did not write.
         *
         * @param restoreOriginalRevision the value
         * @return this builder
         */
        public Builder restoreOriginalRevision(Boolean restoreOriginalRevision) {
            this.restoreOriginalRevision = restoreOriginalRevision;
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
         * The {@code ArgocdResumeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdResumeRequest build() {
            return new ArgocdResumeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdResumeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdResumeRequest fromJson(String json) {
        return Utils.parse(json, ArgocdResumeRequest.class);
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
