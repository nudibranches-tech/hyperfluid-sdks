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
import java.util.UUID;

/**
 * What <code>POST …/style/apply</code> answers: the Change that carries the Style (201), or the
 * open one of the same version (200, <code>created: false</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StyleApplied {
    @JsonProperty("build_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> buildId = JsonField.missing();

    @JsonProperty("change")
    private ChangeRef change;

    @JsonProperty("created")
    private Boolean created;

    @JsonProperty("ui_upgraded")
    private Boolean uiUpgraded;

    @JsonProperty("version")
    private Integer version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleApplied() {}

    private StyleApplied(Builder builder) {
        this.buildId = builder.buildId;
        this.change = builder.change;
        this.created = builder.created;
        this.uiUpgraded = builder.uiUpgraded;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleApplied}.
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
        builder.buildId = buildId;
        builder.change = change;
        builder.created = created;
        builder.uiUpgraded = uiUpgraded;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Build queued for the Change's head; <code>None</code> for an open Change that already had
     * one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> buildId() {
        return buildId.asOptional();
    }

    /**
     * The {@code change} property.
     *
     * @return the value, never null
     */
    public ChangeRef change() {
        return Utils.required(change, "change");
    }

    /**
     * The {@code created} property.
     *
     * @return the value, never null
     */
    public Boolean created() {
        return Utils.required(created, "created");
    }

    /**
     * The product was on Yggdrasil UI 1.0 and moves to 1.1 in the same Change.
     *
     * @return the value, never null
     */
    public Boolean uiUpgraded() {
        return Utils.required(uiUpgraded, "ui_upgraded");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public Integer version() {
        return Utils.required(version, "version");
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
        StyleApplied that = (StyleApplied) o;
        return Objects.equals(buildId, that.buildId)
                && Objects.equals(change, that.change)
                && Objects.equals(created, that.created)
                && Objects.equals(uiUpgraded, that.uiUpgraded)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildId, change, created, uiUpgraded, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleApplied{"
                + "buildId="
                + buildId
                + ", change="
                + change
                + ", created="
                + created
                + ", uiUpgraded="
                + uiUpgraded
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleApplied}. */
    public static final class Builder {
        private JsonField<UUID> buildId = JsonField.missing();
        private ChangeRef change;
        private Boolean created;
        private Boolean uiUpgraded;
        private Integer version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Build queued for the Change's head; <code>None</code> for an open Change that already
         * had one.
         *
         * @param buildId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder buildId(UUID buildId) {
            this.buildId = JsonField.ofNullable(buildId);
            return this;
        }

        /**
         * The {@code change} property.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(ChangeRef change) {
            this.change = change;
            return this;
        }

        /**
         * The {@code created} property.
         *
         * @param created the value
         * @return this builder
         */
        public Builder created(Boolean created) {
            this.created = created;
            return this;
        }

        /**
         * The product was on Yggdrasil UI 1.0 and moves to 1.1 in the same Change.
         *
         * @param uiUpgraded the value
         * @return this builder
         */
        public Builder uiUpgraded(Boolean uiUpgraded) {
            this.uiUpgraded = uiUpgraded;
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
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
         * The {@code StyleApplied}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleApplied build() {
            Utils.checkRequired(change, "change");
            Utils.checkRequired(created, "created");
            Utils.checkRequired(uiUpgraded, "ui_upgraded");
            Utils.checkRequired(version, "version");
            return new StyleApplied(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleApplied}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleApplied fromJson(String json) {
        return Utils.parse(json, StyleApplied.class);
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
