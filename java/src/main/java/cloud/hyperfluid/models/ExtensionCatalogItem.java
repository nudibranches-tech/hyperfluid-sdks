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

/**
 * One catalog extension, as it applies to this instance.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExtensionCatalogItem {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("category")
    private String category;

    @JsonProperty("declared")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DeclaredExtension> declared = JsonField.missing();

    @JsonProperty("depends_on")
    private List<String> dependsOn;

    @JsonProperty("description")
    private String description;

    @JsonProperty("name")
    private String name;

    @JsonProperty("network_egress")
    private Boolean networkEgress;

    @JsonProperty("requires_engine")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> requiresEngine = JsonField.missing();

    @JsonProperty("requires_restart")
    private Boolean requiresRestart;

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ExtensionStatus> status = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExtensionCatalogItem() {}

    private ExtensionCatalogItem(Builder builder) {
        this.available = builder.available;
        this.category = builder.category;
        this.declared = builder.declared;
        this.dependsOn = Utils.copyList(builder.dependsOn);
        this.description = builder.description;
        this.name = builder.name;
        this.networkEgress = builder.networkEgress;
        this.requiresEngine = builder.requiresEngine;
        this.requiresRestart = builder.requiresRestart;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExtensionCatalogItem}.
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
        builder.available = available;
        builder.category = category;
        builder.declared = declared;
        builder.dependsOn = Utils.mutableList(dependsOn);
        builder.description = description;
        builder.name = name;
        builder.networkEgress = networkEgress;
        builder.requiresEngine = requiresEngine;
        builder.requiresRestart = requiresRestart;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether this instance's engine offers it. <code>false</code> explains itself through <code>
     * requires_engine</code>.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * <code>geospatial</code>, <code>federation</code>, <code>ai</code>, <code>search</code>,
     * <code>indexing</code>, <code>types</code>, <code>utilities</code>, <code>observability</code>
     * or <code>security</code>.
     *
     * @return the value, never null
     */
    public String category() {
        return Utils.required(category, "category");
    }

    /**
     * The {@code declared} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DeclaredExtension> declared() {
        return declared.asOptional();
    }

    /**
     * The {@code depends_on} property.
     *
     * @return the value, never null
     */
    public List<String> dependsOn() {
        return Utils.required(dependsOn, "depends_on");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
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
     * The extension opens outbound connections to hosts the tenant picks.
     *
     * @return the value, never null
     */
    public Boolean networkEgress() {
        return Utils.required(networkEgress, "network_egress");
    }

    /**
     * Engine (image flavour) the extension ships in, when it is not the default one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> requiresEngine() {
        return requiresEngine.asOptional();
    }

    /**
     * Enabling it restarts the instances.
     *
     * @return the value, never null
     */
    public Boolean requiresRestart() {
        return Utils.required(requiresRestart, "requires_restart");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ExtensionStatus> status() {
        return status.asOptional();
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
        ExtensionCatalogItem that = (ExtensionCatalogItem) o;
        return Objects.equals(available, that.available)
                && Objects.equals(category, that.category)
                && Objects.equals(declared, that.declared)
                && Objects.equals(dependsOn, that.dependsOn)
                && Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(networkEgress, that.networkEgress)
                && Objects.equals(requiresEngine, that.requiresEngine)
                && Objects.equals(requiresRestart, that.requiresRestart)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                category,
                declared,
                dependsOn,
                description,
                name,
                networkEgress,
                requiresEngine,
                requiresRestart,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ExtensionCatalogItem{"
                + "available="
                + available
                + ", category="
                + category
                + ", declared="
                + declared
                + ", dependsOn="
                + dependsOn
                + ", description="
                + description
                + ", name="
                + name
                + ", networkEgress="
                + networkEgress
                + ", requiresEngine="
                + requiresEngine
                + ", requiresRestart="
                + requiresRestart
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExtensionCatalogItem}. */
    public static final class Builder {
        private Boolean available;
        private String category;
        private JsonField<DeclaredExtension> declared = JsonField.missing();
        private List<String> dependsOn;
        private String description;
        private String name;
        private Boolean networkEgress;
        private JsonField<String> requiresEngine = JsonField.missing();
        private Boolean requiresRestart;
        private JsonField<ExtensionStatus> status = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether this instance's engine offers it. <code>false</code> explains itself through
         * <code>requires_engine</code>.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * <code>geospatial</code>, <code>federation</code>, <code>ai</code>, <code>search</code>,
         * <code>indexing</code>, <code>types</code>, <code>utilities</code>, <code>observability
         * </code> or <code>security</code>.
         *
         * @param category the value
         * @return this builder
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * The {@code declared} property.
         *
         * @param declared the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder declared(DeclaredExtension declared) {
            this.declared = JsonField.ofNullable(declared);
            return this;
        }

        /**
         * The {@code depends_on} property.
         *
         * @param dependsOn the value
         * @return this builder
         */
        public Builder dependsOn(List<String> dependsOn) {
            this.dependsOn = Utils.mutableList(dependsOn);
            return this;
        }

        /**
         * Adds an item to {@code depends_on}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDependsOnItem(String item) {
            if (this.dependsOn == null) {
                this.dependsOn = new ArrayList<>();
            }
            this.dependsOn.add(item);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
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
         * The extension opens outbound connections to hosts the tenant picks.
         *
         * @param networkEgress the value
         * @return this builder
         */
        public Builder networkEgress(Boolean networkEgress) {
            this.networkEgress = networkEgress;
            return this;
        }

        /**
         * Engine (image flavour) the extension ships in, when it is not the default one.
         *
         * @param requiresEngine the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requiresEngine(String requiresEngine) {
            this.requiresEngine = JsonField.ofNullable(requiresEngine);
            return this;
        }

        /**
         * Enabling it restarts the instances.
         *
         * @param requiresRestart the value
         * @return this builder
         */
        public Builder requiresRestart(Boolean requiresRestart) {
            this.requiresRestart = requiresRestart;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(ExtensionStatus status) {
            this.status = JsonField.ofNullable(status);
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
         * The {@code ExtensionCatalogItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExtensionCatalogItem build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(category, "category");
            Utils.checkRequired(dependsOn, "depends_on");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(networkEgress, "network_egress");
            Utils.checkRequired(requiresRestart, "requires_restart");
            return new ExtensionCatalogItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExtensionCatalogItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExtensionCatalogItem fromJson(String json) {
        return Utils.parse(json, ExtensionCatalogItem.class);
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
