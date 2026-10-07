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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataDockResourceGroupsResponse {
    @JsonProperty("catch_all_group")
    private String catchAllGroup;

    @JsonProperty("resource_groups")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TrinoResourceGroups> resourceGroups = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockResourceGroupsResponse() {}

    private DataDockResourceGroupsResponse(Builder builder) {
        this.catchAllGroup = builder.catchAllGroup;
        this.resourceGroups = builder.resourceGroups;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockResourceGroupsResponse}.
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
        builder.catchAllGroup = catchAllGroup;
        builder.resourceGroups = resourceGroups;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the platform-owned group that catches every query no user selector matched.
     *
     * <p>Surfaced so the console can render it as a fixed, non-removable last row. A query matching
     * no selector is REFUSED by Trino, not left ungrouped, so a UI that hides this is a UI in which
     * a user can build a configuration that rejects traffic without ever seeing why.
     *
     * @return the value, never null
     */
    public String catchAllGroup() {
        return Utils.required(catchAllGroup, "catch_all_group");
    }

    /**
     * The {@code resource_groups} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TrinoResourceGroups> resourceGroups() {
        return resourceGroups.asOptional();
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
        DataDockResourceGroupsResponse that = (DataDockResourceGroupsResponse) o;
        return Objects.equals(catchAllGroup, that.catchAllGroup)
                && Objects.equals(resourceGroups, that.resourceGroups)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catchAllGroup, resourceGroups, additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockResourceGroupsResponse{"
                + "catchAllGroup="
                + catchAllGroup
                + ", resourceGroups="
                + resourceGroups
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockResourceGroupsResponse}. */
    public static final class Builder {
        private String catchAllGroup;
        private JsonField<TrinoResourceGroups> resourceGroups = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the platform-owned group that catches every query no user selector matched.
         *
         * <p>Surfaced so the console can render it as a fixed, non-removable last row. A query
         * matching no selector is REFUSED by Trino, not left ungrouped, so a UI that hides this is
         * a UI in which a user can build a configuration that rejects traffic without ever seeing
         * why.
         *
         * @param catchAllGroup the value
         * @return this builder
         */
        public Builder catchAllGroup(String catchAllGroup) {
            this.catchAllGroup = catchAllGroup;
            return this;
        }

        /**
         * The {@code resource_groups} property.
         *
         * @param resourceGroups the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceGroups(TrinoResourceGroups resourceGroups) {
            this.resourceGroups = JsonField.ofNullable(resourceGroups);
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
         * The {@code DataDockResourceGroupsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockResourceGroupsResponse build() {
            Utils.checkRequired(catchAllGroup, "catch_all_group");
            return new DataDockResourceGroupsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockResourceGroupsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockResourceGroupsResponse fromJson(String json) {
        return Utils.parse(json, DataDockResourceGroupsResponse.class);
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
