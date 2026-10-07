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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * FileRouter pipeline request
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateFileRouterPipelineRequest {
    @JsonProperty("default_route")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DestinationConfig> defaultRoute = JsonField.missing();

    @JsonProperty("pipeline")
    private PipelineMetadata pipeline;

    @JsonProperty("routing_rules")
    private Map<String, List<DestinationConfig>> routingRules;

    @JsonProperty("source")
    private FileSorterSourceConfig source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateFileRouterPipelineRequest() {}

    private CreateFileRouterPipelineRequest(Builder builder) {
        this.defaultRoute = builder.defaultRoute;
        this.pipeline = builder.pipeline;
        this.routingRules = Utils.copyMap(builder.routingRules);
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateFileRouterPipelineRequest}.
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
        builder.defaultRoute = defaultRoute;
        builder.pipeline = pipeline;
        builder.routingRules = Utils.mutableMap(routingRules);
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code default_route} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DestinationConfig> defaultRoute() {
        return defaultRoute.asOptional();
    }

    /**
     * The {@code pipeline} property.
     *
     * @return the value, never null
     */
    public PipelineMetadata pipeline() {
        return Utils.required(pipeline, "pipeline");
    }

    /**
     * Routing rules: label -&gt; list of destinations
     *
     * @return the value, never null
     */
    public Map<String, List<DestinationConfig>> routingRules() {
        return Utils.required(routingRules, "routing_rules");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public FileSorterSourceConfig source() {
        return Utils.required(source, "source");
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
        CreateFileRouterPipelineRequest that = (CreateFileRouterPipelineRequest) o;
        return Objects.equals(defaultRoute, that.defaultRoute)
                && Objects.equals(pipeline, that.pipeline)
                && Objects.equals(routingRules, that.routingRules)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(defaultRoute, pipeline, routingRules, source, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateFileRouterPipelineRequest{"
                + "defaultRoute="
                + defaultRoute
                + ", pipeline="
                + pipeline
                + ", routingRules="
                + routingRules
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateFileRouterPipelineRequest}. */
    public static final class Builder {
        private JsonField<DestinationConfig> defaultRoute = JsonField.missing();
        private PipelineMetadata pipeline;
        private Map<String, List<DestinationConfig>> routingRules;
        private FileSorterSourceConfig source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code default_route} property.
         *
         * @param defaultRoute the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultRoute(DestinationConfig defaultRoute) {
            this.defaultRoute = JsonField.ofNullable(defaultRoute);
            return this;
        }

        /**
         * The {@code pipeline} property.
         *
         * @param pipeline the value
         * @return this builder
         */
        public Builder pipeline(PipelineMetadata pipeline) {
            this.pipeline = pipeline;
            return this;
        }

        /**
         * Routing rules: label -&gt; list of destinations
         *
         * @param routingRules the value
         * @return this builder
         */
        public Builder routingRules(Map<String, List<DestinationConfig>> routingRules) {
            this.routingRules = Utils.mutableMap(routingRules);
            return this;
        }

        /**
         * Puts an entry in {@code routing_rules}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putRoutingRulesItem(String key, List<DestinationConfig> item) {
            if (this.routingRules == null) {
                this.routingRules = new LinkedHashMap<>();
            }
            this.routingRules.put(key, item);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(FileSorterSourceConfig source) {
            this.source = source;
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
         * The {@code CreateFileRouterPipelineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateFileRouterPipelineRequest build() {
            Utils.checkRequired(pipeline, "pipeline");
            Utils.checkRequired(routingRules, "routing_rules");
            Utils.checkRequired(source, "source");
            return new CreateFileRouterPipelineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateFileRouterPipelineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateFileRouterPipelineRequest fromJson(String json) {
        return Utils.parse(json, CreateFileRouterPipelineRequest.class);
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
