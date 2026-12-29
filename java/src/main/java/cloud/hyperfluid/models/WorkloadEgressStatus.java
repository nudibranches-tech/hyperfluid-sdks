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
public final class WorkloadEgressStatus {
    @JsonProperty("compliant")
    private Boolean compliant;

    @JsonProperty("enforced")
    private Boolean enforced;

    @JsonProperty("items")
    private List<WorkloadItemStatus> items;

    @JsonProperty("missingLists")
    private List<String> missingLists;

    @JsonProperty("mode")
    private EgressMode mode;

    @JsonProperty("observedGeneration")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> observedGeneration = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadEgressStatus() {}

    private WorkloadEgressStatus(Builder builder) {
        this.compliant = builder.compliant;
        this.enforced = builder.enforced;
        this.items = Utils.copyList(builder.items);
        this.missingLists = Utils.copyList(builder.missingLists);
        this.mode = builder.mode;
        this.observedGeneration = builder.observedGeneration;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadEgressStatus}.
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
        builder.compliant = compliant;
        builder.enforced = enforced;
        builder.items = Utils.mutableList(items);
        builder.missingLists = Utils.mutableList(missingLists);
        builder.mode = mode;
        builder.observedGeneration = observedGeneration;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Every attached list exists and every item of it is Accepted and held by the environment.
     *
     * @return the value, never null
     */
    public Boolean compliant() {
        return Utils.required(compliant, "compliant");
    }

    /**
     * The workload's egress policy is in force in the <code>Enforced</code> mode.
     *
     * @return the value, never null
     */
    public Boolean enforced() {
        return Utils.required(enforced, "enforced");
    }

    /**
     * Items of the attached lists and of what the environment applies. At most 200 are listed.
     *
     * @return the value, empty when unset
     */
    public Optional<List<WorkloadItemStatus>> items() {
        return Optional.ofNullable(items);
    }

    /**
     * The {@code missingLists} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> missingLists() {
        return Optional.ofNullable(missingLists);
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public EgressMode mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The {@code observedGeneration} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> observedGeneration() {
        return observedGeneration.asOptional();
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
        WorkloadEgressStatus that = (WorkloadEgressStatus) o;
        return Objects.equals(compliant, that.compliant)
                && Objects.equals(enforced, that.enforced)
                && Objects.equals(items, that.items)
                && Objects.equals(missingLists, that.missingLists)
                && Objects.equals(mode, that.mode)
                && Objects.equals(observedGeneration, that.observedGeneration)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                compliant,
                enforced,
                items,
                missingLists,
                mode,
                observedGeneration,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadEgressStatus{"
                + "compliant="
                + compliant
                + ", enforced="
                + enforced
                + ", items="
                + items
                + ", missingLists="
                + missingLists
                + ", mode="
                + mode
                + ", observedGeneration="
                + observedGeneration
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadEgressStatus}. */
    public static final class Builder {
        private Boolean compliant;
        private Boolean enforced;
        private List<WorkloadItemStatus> items;
        private List<String> missingLists;
        private EgressMode mode;
        private JsonField<Long> observedGeneration = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Every attached list exists and every item of it is Accepted and held by the environment.
         *
         * @param compliant the value
         * @return this builder
         */
        public Builder compliant(Boolean compliant) {
            this.compliant = compliant;
            return this;
        }

        /**
         * The workload's egress policy is in force in the <code>Enforced</code> mode.
         *
         * @param enforced the value
         * @return this builder
         */
        public Builder enforced(Boolean enforced) {
            this.enforced = enforced;
            return this;
        }

        /**
         * Items of the attached lists and of what the environment applies. At most 200 are listed.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<WorkloadItemStatus> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(WorkloadItemStatus item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The {@code missingLists} property.
         *
         * @param missingLists the value
         * @return this builder
         */
        public Builder missingLists(List<String> missingLists) {
            this.missingLists = Utils.mutableList(missingLists);
            return this;
        }

        /**
         * Adds an item to {@code missingLists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMissingListsItem(String item) {
            if (this.missingLists == null) {
                this.missingLists = new ArrayList<>();
            }
            this.missingLists.add(item);
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(EgressMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The {@code observedGeneration} property.
         *
         * @param observedGeneration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder observedGeneration(Long observedGeneration) {
            this.observedGeneration = JsonField.ofNullable(observedGeneration);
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
         * The {@code WorkloadEgressStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadEgressStatus build() {
            Utils.checkRequired(compliant, "compliant");
            Utils.checkRequired(enforced, "enforced");
            Utils.checkRequired(mode, "mode");
            return new WorkloadEgressStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadEgressStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadEgressStatus fromJson(String json) {
        return Utils.parse(json, WorkloadEgressStatus.class);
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
