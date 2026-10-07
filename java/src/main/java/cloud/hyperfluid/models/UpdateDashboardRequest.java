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
public final class UpdateDashboardRequest {
    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("refresh_interval_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> refreshIntervalSeconds = JsonField.missing();

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DashboardStatus> status = JsonField.missing();

    @JsonProperty("variables")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<DashboardVariable>> variables = JsonField.missing();

    @JsonProperty("widgets")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<DashboardWidget>> widgets = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateDashboardRequest() {}

    private UpdateDashboardRequest(Builder builder) {
        this.containerAppId = builder.containerAppId;
        this.description = builder.description;
        this.name = builder.name;
        this.refreshIntervalSeconds = builder.refreshIntervalSeconds;
        this.status = builder.status;
        this.variables = builder.variables.map(Utils::copyList);
        this.widgets = builder.widgets.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateDashboardRequest}.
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
        builder.status = status;
        builder.variables = variables.map(Utils::mutableList);
        builder.widgets = widgets.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Attach the dashboard to a Container App (issue #4727). Omit to leave unchanged; like the
     * refresh interval, it cannot be cleared through this request.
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
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Set to <code>Some(None)</code> semantics via a sentinel is avoided — send the new interval,
     * or omit to leave unchanged (issue #2958).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> refreshIntervalSeconds() {
        return refreshIntervalSeconds.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DashboardStatus> status() {
        return status.asOptional();
    }

    /**
     * Full replacement of the variable list when present (issue #2948).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<DashboardVariable>> variables() {
        return variables.asOptional();
    }

    /**
     * Full replacement of the widget list when present (the spec is one document; partial widget
     * patches are a client-side concern).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<DashboardWidget>> widgets() {
        return widgets.asOptional();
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
        UpdateDashboardRequest that = (UpdateDashboardRequest) o;
        return Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(refreshIntervalSeconds, that.refreshIntervalSeconds)
                && Objects.equals(status, that.status)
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
                status,
                variables,
                widgets,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateDashboardRequest{"
                + "containerAppId="
                + containerAppId
                + ", description="
                + description
                + ", name="
                + name
                + ", refreshIntervalSeconds="
                + refreshIntervalSeconds
                + ", status="
                + status
                + ", variables="
                + variables
                + ", widgets="
                + widgets
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateDashboardRequest}. */
    public static final class Builder {
        private JsonField<UUID> containerAppId = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<Integer> refreshIntervalSeconds = JsonField.missing();
        private JsonField<DashboardStatus> status = JsonField.missing();
        private JsonField<List<DashboardVariable>> variables = JsonField.missing();
        private JsonField<List<DashboardWidget>> widgets = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Attach the dashboard to a Container App (issue #4727). Omit to leave unchanged; like the
         * refresh interval, it cannot be cleared through this request.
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
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Set to <code>Some(None)</code> semantics via a sentinel is avoided — send the new
         * interval, or omit to leave unchanged (issue #2958).
         *
         * @param refreshIntervalSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refreshIntervalSeconds(Integer refreshIntervalSeconds) {
            this.refreshIntervalSeconds = JsonField.ofNullable(refreshIntervalSeconds);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(DashboardStatus status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * Full replacement of the variable list when present (issue #2948).
         *
         * @param variables the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder variables(List<DashboardVariable> variables) {
            this.variables = JsonField.ofNullable(Utils.mutableList(variables));
            return this;
        }

        /**
         * Adds an item to {@code variables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVariablesItem(DashboardVariable item) {
            List<DashboardVariable> items = this.variables.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.variables = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Full replacement of the widget list when present (the spec is one document; partial
         * widget patches are a client-side concern).
         *
         * @param widgets the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder widgets(List<DashboardWidget> widgets) {
            this.widgets = JsonField.ofNullable(Utils.mutableList(widgets));
            return this;
        }

        /**
         * Adds an item to {@code widgets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWidgetsItem(DashboardWidget item) {
            List<DashboardWidget> items = this.widgets.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.widgets = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code UpdateDashboardRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateDashboardRequest build() {
            return new UpdateDashboardRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateDashboardRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateDashboardRequest fromJson(String json) {
        return Utils.parse(json, UpdateDashboardRequest.class);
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
