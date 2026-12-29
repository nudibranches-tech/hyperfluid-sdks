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
 * One kind of the closed connector catalog.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StreamConnectorKindResponse {
    @JsonProperty("config_schema")
    private Map<String, Object> configSchema;

    @JsonProperty("default_tasks_max")
    private Integer defaultTasksMax;

    @JsonProperty("direction")
    private ConnectorDirectionDto direction;

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("external_endpoint")
    private Boolean externalEndpoint;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("license")
    private String license;

    @JsonProperty("max_tasks_max")
    private Integer maxTasksMax;

    @JsonProperty("plugin_version")
    private String pluginVersion;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StreamConnectorKindResponse() {}

    private StreamConnectorKindResponse(Builder builder) {
        this.configSchema = Utils.copyMap(builder.configSchema);
        this.defaultTasksMax = builder.defaultTasksMax;
        this.direction = builder.direction;
        this.displayName = builder.displayName;
        this.externalEndpoint = builder.externalEndpoint;
        this.kind = builder.kind;
        this.license = builder.license;
        this.maxTasksMax = builder.maxTasksMax;
        this.pluginVersion = builder.pluginVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StreamConnectorKindResponse}.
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
        builder.configSchema = Utils.mutableMap(configSchema);
        builder.defaultTasksMax = defaultTasksMax;
        builder.direction = direction;
        builder.displayName = displayName;
        builder.externalEndpoint = externalEndpoint;
        builder.kind = kind;
        builder.license = license;
        builder.maxTasksMax = maxTasksMax;
        builder.pluginVersion = pluginVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The JSON Schema of the config member of this kind (<code>x-config-key</code> names the member
     * of the request's <code>config</code> object that holds it).
     *
     * @return the value, never null
     */
    public Map<String, Object> configSchema() {
        return Utils.required(configSchema, "config_schema");
    }

    /**
     * The <code>tasks_max</code> a connector of this kind gets when the request leaves it out.
     *
     * @return the value, never null
     */
    public Integer defaultTasksMax() {
        return Utils.required(defaultTasksMax, "default_tasks_max");
    }

    /**
     * The {@code direction} property.
     *
     * @return the value, never null
     */
    public ConnectorDirectionDto direction() {
        return Utils.required(direction, "direction");
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * The connector dials a host outside the platform: it needs the organization's <code>
     * stream_connect_external_endpoints</code> rule.
     *
     * @return the value, never null
     */
    public Boolean externalEndpoint() {
        return Utils.required(externalEndpoint, "external_endpoint");
    }

    /**
     * <code>postgres-cdc</code>, <code>iceberg-sink</code>, <code>http-sink</code>, <code>s3-sink
     * </code>, <code>s3-source</code>, <code>jdbc-sink</code>, <code>mqtt-source</code> or <code>
     * mqtt-sink</code>.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code license} property.
     *
     * @return the value, never null
     */
    public String license() {
        return Utils.required(license, "license");
    }

    /**
     * The most <code>tasks_max</code> a connector of this kind accepts.
     *
     * @return the value, never null
     */
    public Integer maxTasksMax() {
        return Utils.required(maxTasksMax, "max_tasks_max");
    }

    /**
     * The {@code plugin_version} property.
     *
     * @return the value, never null
     */
    public String pluginVersion() {
        return Utils.required(pluginVersion, "plugin_version");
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
        StreamConnectorKindResponse that = (StreamConnectorKindResponse) o;
        return Objects.equals(configSchema, that.configSchema)
                && Objects.equals(defaultTasksMax, that.defaultTasksMax)
                && Objects.equals(direction, that.direction)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(externalEndpoint, that.externalEndpoint)
                && Objects.equals(kind, that.kind)
                && Objects.equals(license, that.license)
                && Objects.equals(maxTasksMax, that.maxTasksMax)
                && Objects.equals(pluginVersion, that.pluginVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                configSchema,
                defaultTasksMax,
                direction,
                displayName,
                externalEndpoint,
                kind,
                license,
                maxTasksMax,
                pluginVersion,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StreamConnectorKindResponse{"
                + "configSchema="
                + configSchema
                + ", defaultTasksMax="
                + defaultTasksMax
                + ", direction="
                + direction
                + ", displayName="
                + displayName
                + ", externalEndpoint="
                + externalEndpoint
                + ", kind="
                + kind
                + ", license="
                + license
                + ", maxTasksMax="
                + maxTasksMax
                + ", pluginVersion="
                + pluginVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StreamConnectorKindResponse}. */
    public static final class Builder {
        private Map<String, Object> configSchema;
        private Integer defaultTasksMax;
        private ConnectorDirectionDto direction;
        private String displayName;
        private Boolean externalEndpoint;
        private String kind;
        private String license;
        private Integer maxTasksMax;
        private String pluginVersion;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The JSON Schema of the config member of this kind (<code>x-config-key</code> names the
         * member of the request's <code>config</code> object that holds it).
         *
         * @param configSchema the value
         * @return this builder
         */
        public Builder configSchema(Map<String, Object> configSchema) {
            this.configSchema = Utils.mutableMap(configSchema);
            return this;
        }

        /**
         * Puts an entry in {@code config_schema}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConfigSchemaItem(String key, Object item) {
            if (this.configSchema == null) {
                this.configSchema = new LinkedHashMap<>();
            }
            this.configSchema.put(key, item);
            return this;
        }

        /**
         * The <code>tasks_max</code> a connector of this kind gets when the request leaves it out.
         *
         * @param defaultTasksMax the value
         * @return this builder
         */
        public Builder defaultTasksMax(Integer defaultTasksMax) {
            this.defaultTasksMax = defaultTasksMax;
            return this;
        }

        /**
         * The {@code direction} property.
         *
         * @param direction the value
         * @return this builder
         */
        public Builder direction(ConnectorDirectionDto direction) {
            this.direction = direction;
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * The connector dials a host outside the platform: it needs the organization's <code>
         * stream_connect_external_endpoints</code> rule.
         *
         * @param externalEndpoint the value
         * @return this builder
         */
        public Builder externalEndpoint(Boolean externalEndpoint) {
            this.externalEndpoint = externalEndpoint;
            return this;
        }

        /**
         * <code>postgres-cdc</code>, <code>iceberg-sink</code>, <code>http-sink</code>, <code>
         * s3-sink</code>, <code>s3-source</code>, <code>jdbc-sink</code>, <code>mqtt-source</code>
         * or <code>mqtt-sink</code>.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code license} property.
         *
         * @param license the value
         * @return this builder
         */
        public Builder license(String license) {
            this.license = license;
            return this;
        }

        /**
         * The most <code>tasks_max</code> a connector of this kind accepts.
         *
         * @param maxTasksMax the value
         * @return this builder
         */
        public Builder maxTasksMax(Integer maxTasksMax) {
            this.maxTasksMax = maxTasksMax;
            return this;
        }

        /**
         * The {@code plugin_version} property.
         *
         * @param pluginVersion the value
         * @return this builder
         */
        public Builder pluginVersion(String pluginVersion) {
            this.pluginVersion = pluginVersion;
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
         * The {@code StreamConnectorKindResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StreamConnectorKindResponse build() {
            Utils.checkRequired(configSchema, "config_schema");
            Utils.checkRequired(defaultTasksMax, "default_tasks_max");
            Utils.checkRequired(direction, "direction");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(externalEndpoint, "external_endpoint");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(license, "license");
            Utils.checkRequired(maxTasksMax, "max_tasks_max");
            Utils.checkRequired(pluginVersion, "plugin_version");
            return new StreamConnectorKindResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code StreamConnectorKindResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StreamConnectorKindResponse fromJson(String json) {
        return Utils.parse(json, StreamConnectorKindResponse.class);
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
