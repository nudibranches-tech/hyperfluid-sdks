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
 * One backend a tenant may pick.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeBackendView {
    @JsonProperty("access_modes")
    private List<VolumeAccessMode> accessModes;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("harbors")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> harbors = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("is_default")
    private Boolean isDefault;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("volume_modes")
    private List<VolumeMode> volumeModes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeBackendView() {}

    private VolumeBackendView(Builder builder) {
        this.accessModes = Utils.copyList(builder.accessModes);
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.harbors = builder.harbors.map(Utils::copyList);
        this.id = builder.id;
        this.isDefault = builder.isDefault;
        this.ready = builder.ready;
        this.volumeModes = Utils.copyList(builder.volumeModes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeBackendView}.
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
        builder.accessModes = Utils.mutableList(accessModes);
        builder.description = description;
        builder.displayName = displayName;
        builder.harbors = harbors.map(Utils::mutableList);
        builder.id = id;
        builder.isDefault = isDefault;
        builder.ready = ready;
        builder.volumeModes = Utils.mutableList(volumeModes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_modes} property.
     *
     * @return the value, never null
     */
    public List<VolumeAccessMode> accessModes() {
        return Utils.required(accessModes, "access_modes");
    }

    /**
     * Written by the platform administrator, shown as is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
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
     * The organization's harbors (slugs) the grant restricts the backend to; <code>null</code>
     * means every harbor.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> harbors() {
        return harbors.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The backend is the <code>default</code> below.
     *
     * @return the value, never null
     */
    public Boolean isDefault() {
        return Utils.required(isDefault, "is_default");
    }

    /**
     * The operator declared the backend <code>Ready</code>. A backend that is not is listed, but a
     * create naming it is refused.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code volume_modes} property.
     *
     * @return the value, never null
     */
    public List<VolumeMode> volumeModes() {
        return Utils.required(volumeModes, "volume_modes");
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
        VolumeBackendView that = (VolumeBackendView) o;
        return Objects.equals(accessModes, that.accessModes)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(harbors, that.harbors)
                && Objects.equals(id, that.id)
                && Objects.equals(isDefault, that.isDefault)
                && Objects.equals(ready, that.ready)
                && Objects.equals(volumeModes, that.volumeModes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessModes,
                description,
                displayName,
                harbors,
                id,
                isDefault,
                ready,
                volumeModes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeBackendView{"
                + "accessModes="
                + accessModes
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", harbors="
                + harbors
                + ", id="
                + id
                + ", isDefault="
                + isDefault
                + ", ready="
                + ready
                + ", volumeModes="
                + volumeModes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeBackendView}. */
    public static final class Builder {
        private List<VolumeAccessMode> accessModes;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private JsonField<List<String>> harbors = JsonField.missing();
        private String id;
        private Boolean isDefault;
        private Boolean ready;
        private List<VolumeMode> volumeModes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_modes} property.
         *
         * @param accessModes the value
         * @return this builder
         */
        public Builder accessModes(List<VolumeAccessMode> accessModes) {
            this.accessModes = Utils.mutableList(accessModes);
            return this;
        }

        /**
         * Adds an item to {@code access_modes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAccessModesItem(VolumeAccessMode item) {
            if (this.accessModes == null) {
                this.accessModes = new ArrayList<>();
            }
            this.accessModes.add(item);
            return this;
        }

        /**
         * Written by the platform administrator, shown as is.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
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
         * The organization's harbors (slugs) the grant restricts the backend to; <code>null</code>
         * means every harbor.
         *
         * @param harbors the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harbors(List<String> harbors) {
            this.harbors = JsonField.ofNullable(Utils.mutableList(harbors));
            return this;
        }

        /**
         * Adds an item to {@code harbors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHarborsItem(String item) {
            List<String> items = this.harbors.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.harbors = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The backend is the <code>default</code> below.
         *
         * @param isDefault the value
         * @return this builder
         */
        public Builder isDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }

        /**
         * The operator declared the backend <code>Ready</code>. A backend that is not is listed,
         * but a create naming it is refused.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code volume_modes} property.
         *
         * @param volumeModes the value
         * @return this builder
         */
        public Builder volumeModes(List<VolumeMode> volumeModes) {
            this.volumeModes = Utils.mutableList(volumeModes);
            return this;
        }

        /**
         * Adds an item to {@code volume_modes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVolumeModesItem(VolumeMode item) {
            if (this.volumeModes == null) {
                this.volumeModes = new ArrayList<>();
            }
            this.volumeModes.add(item);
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
         * The {@code VolumeBackendView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeBackendView build() {
            Utils.checkRequired(accessModes, "access_modes");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(isDefault, "is_default");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(volumeModes, "volume_modes");
            return new VolumeBackendView(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeBackendView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeBackendView fromJson(String json) {
        return Utils.parse(json, VolumeBackendView.class);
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
