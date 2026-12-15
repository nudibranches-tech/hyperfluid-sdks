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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class ForeignAirflowConnectionsResponse {
    @JsonProperty("changed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> changedAt = JsonField.missing();

    @JsonProperty("connections")
    private List<ForeignAirflowConnectionResponse> connections;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ForeignAirflowConnectionsResponse() {}

    private ForeignAirflowConnectionsResponse(Builder builder) {
        this.changedAt = builder.changedAt;
        this.connections = Utils.copyList(builder.connections);
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ForeignAirflowConnectionsResponse}.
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
        builder.changedAt = changedAt;
        builder.connections = Utils.mutableList(connections);
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When the operator last saw the inventory change (RFC 3339); absent until it has published
     * one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> changedAt() {
        return changedAt.asOptional();
    }

    /**
     * The {@code connections} property.
     *
     * @return the value, never null
     */
    public List<ForeignAirflowConnectionResponse> connections() {
        return Utils.required(connections, "connections");
    }

    /**
     * The operator capped the inventory or stopped its listing early.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        ForeignAirflowConnectionsResponse that = (ForeignAirflowConnectionsResponse) o;
        return Objects.equals(changedAt, that.changedAt)
                && Objects.equals(connections, that.connections)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(changedAt, connections, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "ForeignAirflowConnectionsResponse{"
                + "changedAt="
                + changedAt
                + ", connections="
                + connections
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ForeignAirflowConnectionsResponse}. */
    public static final class Builder {
        private JsonField<String> changedAt = JsonField.missing();
        private List<ForeignAirflowConnectionResponse> connections;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When the operator last saw the inventory change (RFC 3339); absent until it has published
         * one.
         *
         * @param changedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changedAt(String changedAt) {
            this.changedAt = JsonField.ofNullable(changedAt);
            return this;
        }

        /**
         * The {@code connections} property.
         *
         * @param connections the value
         * @return this builder
         */
        public Builder connections(List<ForeignAirflowConnectionResponse> connections) {
            this.connections = Utils.mutableList(connections);
            return this;
        }

        /**
         * Adds an item to {@code connections}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConnectionsItem(ForeignAirflowConnectionResponse item) {
            if (this.connections == null) {
                this.connections = new ArrayList<>();
            }
            this.connections.add(item);
            return this;
        }

        /**
         * The operator capped the inventory or stopped its listing early.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code ForeignAirflowConnectionsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ForeignAirflowConnectionsResponse build() {
            Utils.checkRequired(connections, "connections");
            Utils.checkRequired(truncated, "truncated");
            return new ForeignAirflowConnectionsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ForeignAirflowConnectionsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ForeignAirflowConnectionsResponse fromJson(String json) {
        return Utils.parse(json, ForeignAirflowConnectionsResponse.class);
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
