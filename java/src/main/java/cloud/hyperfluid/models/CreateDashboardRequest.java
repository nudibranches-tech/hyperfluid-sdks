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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateDashboardRequest {
    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("refresh_interval_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> refreshIntervalSeconds = JsonField.missing();

    @JsonProperty("variables")
    private List<DashboardVariable> variables;

    @JsonProperty("widgets")
    private List<DashboardWidget> widgets;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateDashboardRequest() {}

    private CreateDashboardRequest(Builder builder) {
        this.containerAppId = builder.containerAppId;
        this.description = builder.description;
        this.name = builder.name;
        this.refreshIntervalSeconds = builder.refreshIntervalSeconds;
        this.variables = Utils.copyList(builder.variables);
        this.widgets = Utils.copyList(builder.widgets);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateDashboardRequest}.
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
        builder.containerAppId = containerAppId;
        builder.description = description;
        builder.name = name;
        builder.refreshIntervalSeconds = refreshIntervalSeconds;
        builder.variables = Utils.mutableList(variables);
        builder.widgets = Utils.mutableList(widgets);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Attach the dashboard to a Container App of the same organization and Harbor (issue #4727).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> containerAppId() {
        return containerAppId.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code refresh_interval_seconds} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> refreshIntervalSeconds() {
        return refreshIntervalSeconds.asOptional();
    }

    /**
     * The {@code variables} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DashboardVariable>> variables() {
        return Optional.ofNullable(variables);
    }

    /**
     * The {@code widgets} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DashboardWidget>> widgets() {
        return Optional.ofNullable(widgets);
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
        CreateDashboardRequest that = (CreateDashboardRequest) o;
        return Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(refreshIntervalSeconds, that.refreshIntervalSeconds)
                && Objects.equals(variables, that.variables)
                && Objects.equals(widgets, that.widgets)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                containerAppId,
                description,
                name,
                refreshIntervalSeconds,
                variables,
                widgets,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateDashboardRequest{"
                + "containerAppId="
                + containerAppId
                + ", description="
                + description
                + ", name="
                + name
                + ", refreshIntervalSeconds="
                + refreshIntervalSeconds
                + ", variables="
                + variables
                + ", widgets="
                + widgets
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateDashboardRequest}. */
    public static final class Builder {
        private JsonField<UUID> containerAppId = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private String name;
        private JsonField<Integer> refreshIntervalSeconds = JsonField.missing();
        private List<DashboardVariable> variables;
        private List<DashboardWidget> widgets;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Attach the dashboard to a Container App of the same organization and Harbor (issue
         * #4727).
         *
         * @param containerAppId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = JsonField.ofNullable(containerAppId);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code refresh_interval_seconds} property.
         *
         * @param refreshIntervalSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refreshIntervalSeconds(Integer refreshIntervalSeconds) {
            this.refreshIntervalSeconds = JsonField.ofNullable(refreshIntervalSeconds);
            return this;
        }

        /**
         * The {@code variables} property.
         *
         * @param variables the value
         * @return this builder
         */
        public Builder variables(List<DashboardVariable> variables) {
            this.variables = Utils.mutableList(variables);
            return this;
        }

        /**
         * Adds an item to {@code variables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVariablesItem(DashboardVariable item) {
            if (this.variables == null) {
                this.variables = new ArrayList<>();
            }
            this.variables.add(item);
            return this;
        }

        /**
         * The {@code widgets} property.
         *
         * @param widgets the value
         * @return this builder
         */
        public Builder widgets(List<DashboardWidget> widgets) {
            this.widgets = Utils.mutableList(widgets);
            return this;
        }

        /**
         * Adds an item to {@code widgets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWidgetsItem(DashboardWidget item) {
            if (this.widgets == null) {
                this.widgets = new ArrayList<>();
            }
            this.widgets.add(item);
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
         * The {@code CreateDashboardRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateDashboardRequest build() {
            Utils.checkRequired(name, "name");
            return new CreateDashboardRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateDashboardRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateDashboardRequest fromJson(String json) {
        return Utils.parse(json, CreateDashboardRequest.class);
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
