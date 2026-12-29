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

/**
 * The organization's egress list changed: it follows the platform, or keeps its own list of <code>
 * entries</code> entries.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressOrganizationListChangedLog {
    @JsonProperty("entries")
    private Integer entries;

    @JsonProperty("follows_platform")
    private Boolean followsPlatform;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressOrganizationListChangedLog() {}

    private EgressOrganizationListChangedLog(Builder builder) {
        this.entries = builder.entries;
        this.followsPlatform = builder.followsPlatform;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressOrganizationListChangedLog}.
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
        builder.entries = entries;
        builder.followsPlatform = followsPlatform;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code entries} property.
     *
     * @return the value, never null
     */
    public Integer entries() {
        return Utils.required(entries, "entries");
    }

    /**
     * The {@code follows_platform} property.
     *
     * @return the value, never null
     */
    public Boolean followsPlatform() {
        return Utils.required(followsPlatform, "follows_platform");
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
        EgressOrganizationListChangedLog that = (EgressOrganizationListChangedLog) o;
        return Objects.equals(entries, that.entries)
                && Objects.equals(followsPlatform, that.followsPlatform)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entries, followsPlatform, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressOrganizationListChangedLog{"
                + "entries="
                + entries
                + ", followsPlatform="
                + followsPlatform
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressOrganizationListChangedLog}. */
    public static final class Builder {
        private Integer entries;
        private Boolean followsPlatform;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code entries} property.
         *
         * @param entries the value
         * @return this builder
         */
        public Builder entries(Integer entries) {
            this.entries = entries;
            return this;
        }

        /**
         * The {@code follows_platform} property.
         *
         * @param followsPlatform the value
         * @return this builder
         */
        public Builder followsPlatform(Boolean followsPlatform) {
            this.followsPlatform = followsPlatform;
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
         * The {@code EgressOrganizationListChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressOrganizationListChangedLog build() {
            Utils.checkRequired(entries, "entries");
            Utils.checkRequired(followsPlatform, "follows_platform");
            return new EgressOrganizationListChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressOrganizationListChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressOrganizationListChangedLog fromJson(String json) {
        return Utils.parse(json, EgressOrganizationListChangedLog.class);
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
