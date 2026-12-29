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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpServersView {
    @JsonProperty("offered")
    private List<McpOfferedServer> offered;

    @JsonProperty("servers")
    private List<McpServerSummary> servers;

    @JsonProperty("write_tools_allowed")
    private Boolean writeToolsAllowed;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServersView() {}

    private McpServersView(Builder builder) {
        this.offered = Utils.copyList(builder.offered);
        this.servers = Utils.copyList(builder.servers);
        this.writeToolsAllowed = builder.writeToolsAllowed;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServersView}.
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
        builder.offered = Utils.mutableList(offered);
        builder.servers = Utils.mutableList(servers);
        builder.writeToolsAllowed = writeToolsAllowed;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code offered} property.
     *
     * @return the value, never null
     */
    public List<McpOfferedServer> offered() {
        return Utils.required(offered, "offered");
    }

    /**
     * The {@code servers} property.
     *
     * @return the value, never null
     */
    public List<McpServerSummary> servers() {
        return Utils.required(servers, "servers");
    }

    /**
     * The {@code write_tools_allowed} property.
     *
     * @return the value, never null
     */
    public Boolean writeToolsAllowed() {
        return Utils.required(writeToolsAllowed, "write_tools_allowed");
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
        McpServersView that = (McpServersView) o;
        return Objects.equals(offered, that.offered)
                && Objects.equals(servers, that.servers)
                && Objects.equals(writeToolsAllowed, that.writeToolsAllowed)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(offered, servers, writeToolsAllowed, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServersView{"
                + "offered="
                + offered
                + ", servers="
                + servers
                + ", writeToolsAllowed="
                + writeToolsAllowed
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServersView}. */
    public static final class Builder {
        private List<McpOfferedServer> offered;
        private List<McpServerSummary> servers;
        private Boolean writeToolsAllowed;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code offered} property.
         *
         * @param offered the value
         * @return this builder
         */
        public Builder offered(List<McpOfferedServer> offered) {
            this.offered = Utils.mutableList(offered);
            return this;
        }

        /**
         * Adds an item to {@code offered}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOfferedItem(McpOfferedServer item) {
            if (this.offered == null) {
                this.offered = new ArrayList<>();
            }
            this.offered.add(item);
            return this;
        }

        /**
         * The {@code servers} property.
         *
         * @param servers the value
         * @return this builder
         */
        public Builder servers(List<McpServerSummary> servers) {
            this.servers = Utils.mutableList(servers);
            return this;
        }

        /**
         * Adds an item to {@code servers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addServersItem(McpServerSummary item) {
            if (this.servers == null) {
                this.servers = new ArrayList<>();
            }
            this.servers.add(item);
            return this;
        }

        /**
         * The {@code write_tools_allowed} property.
         *
         * @param writeToolsAllowed the value
         * @return this builder
         */
        public Builder writeToolsAllowed(Boolean writeToolsAllowed) {
            this.writeToolsAllowed = writeToolsAllowed;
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
         * The {@code McpServersView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServersView build() {
            Utils.checkRequired(offered, "offered");
            Utils.checkRequired(servers, "servers");
            Utils.checkRequired(writeToolsAllowed, "write_tools_allowed");
            return new McpServersView(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServersView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServersView fromJson(String json) {
        return Utils.parse(json, McpServersView.class);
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
