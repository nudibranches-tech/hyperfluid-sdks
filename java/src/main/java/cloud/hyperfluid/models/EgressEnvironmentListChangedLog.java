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
 * An environment's egress list changed: it follows its organization, or keeps its own list of
 * <code>entries</code> entries.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressEnvironmentListChangedLog {
    @JsonProperty("entries")
    private Integer entries;

    @JsonProperty("follows_organization")
    private Boolean followsOrganization;

    @JsonProperty("harbor_id")
    private UUID harborId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressEnvironmentListChangedLog() {}

    private EgressEnvironmentListChangedLog(Builder builder) {
        this.entries = builder.entries;
        this.followsOrganization = builder.followsOrganization;
        this.harborId = builder.harborId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressEnvironmentListChangedLog}.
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
        builder.followsOrganization = followsOrganization;
        builder.harborId = harborId;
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
     * The {@code follows_organization} property.
     *
     * @return the value, never null
     */
    public Boolean followsOrganization() {
        return Utils.required(followsOrganization, "follows_organization");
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
        EgressEnvironmentListChangedLog that = (EgressEnvironmentListChangedLog) o;
        return Objects.equals(entries, that.entries)
                && Objects.equals(followsOrganization, that.followsOrganization)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entries, followsOrganization, harborId, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressEnvironmentListChangedLog{"
                + "entries="
                + entries
                + ", followsOrganization="
                + followsOrganization
                + ", harborId="
                + harborId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressEnvironmentListChangedLog}. */
    public static final class Builder {
        private Integer entries;
        private Boolean followsOrganization;
        private UUID harborId;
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
         * The {@code follows_organization} property.
         *
         * @param followsOrganization the value
         * @return this builder
         */
        public Builder followsOrganization(Boolean followsOrganization) {
            this.followsOrganization = followsOrganization;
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
         * The {@code EgressEnvironmentListChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressEnvironmentListChangedLog build() {
            Utils.checkRequired(entries, "entries");
            Utils.checkRequired(followsOrganization, "follows_organization");
            Utils.checkRequired(harborId, "harbor_id");
            return new EgressEnvironmentListChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressEnvironmentListChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressEnvironmentListChangedLog fromJson(String json) {
        return Utils.parse(json, EgressEnvironmentListChangedLog.class);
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
