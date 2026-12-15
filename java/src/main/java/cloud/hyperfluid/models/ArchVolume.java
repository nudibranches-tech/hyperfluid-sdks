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

/**
 * A disk attached to a part.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchVolume {
    @JsonProperty("backed_up")
    private Boolean backedUp;

    @JsonProperty("declared_in")
    private FactOrigin declaredIn;

    @JsonProperty("mount_path")
    private String mountPath;

    @JsonProperty("name")
    private String name;

    @JsonProperty("part")
    private String part;

    @JsonProperty("size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> size = JsonField.missing();

    @JsonProperty("size_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FactOrigin> sizeFrom = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchVolume() {}

    private ArchVolume(Builder builder) {
        this.backedUp = builder.backedUp;
        this.declaredIn = builder.declaredIn;
        this.mountPath = builder.mountPath;
        this.name = builder.name;
        this.part = builder.part;
        this.size = builder.size;
        this.sizeFrom = builder.sizeFrom;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchVolume}.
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
        builder.backedUp = backedUp;
        builder.declaredIn = declaredIn;
        builder.mountPath = mountPath;
        builder.name = name;
        builder.part = part;
        builder.size = size;
        builder.sizeFrom = sizeFrom;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether anything backs it up. Nothing does today: "Backups: none".
     *
     * @return the value, never null
     */
    public Boolean backedUp() {
        return Utils.required(backedUp, "backed_up");
    }

    /**
     * The {@code declared_in} property.
     *
     * @return the value, never null
     */
    public FactOrigin declaredIn() {
        return Utils.required(declaredIn, "declared_in");
    }

    /**
     * The {@code mount_path} property.
     *
     * @return the value, never null
     */
    public String mountPath() {
        return Utils.required(mountPath, "mount_path");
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
     * The {@code part} property.
     *
     * @return the value, never null
     */
    public String part() {
        return Utils.required(part, "part");
    }

    /**
     * The {@code size} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> size() {
        return size.asOptional();
    }

    /**
     * The {@code size_from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FactOrigin> sizeFrom() {
        return sizeFrom.asOptional();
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
        ArchVolume that = (ArchVolume) o;
        return Objects.equals(backedUp, that.backedUp)
                && Objects.equals(declaredIn, that.declaredIn)
                && Objects.equals(mountPath, that.mountPath)
                && Objects.equals(name, that.name)
                && Objects.equals(part, that.part)
                && Objects.equals(size, that.size)
                && Objects.equals(sizeFrom, that.sizeFrom)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backedUp, declaredIn, mountPath, name, part, size, sizeFrom, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchVolume{"
                + "backedUp="
                + backedUp
                + ", declaredIn="
                + declaredIn
                + ", mountPath="
                + mountPath
                + ", name="
                + name
                + ", part="
                + part
                + ", size="
                + size
                + ", sizeFrom="
                + sizeFrom
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchVolume}. */
    public static final class Builder {
        private Boolean backedUp;
        private FactOrigin declaredIn;
        private String mountPath;
        private String name;
        private String part;
        private JsonField<String> size = JsonField.missing();
        private JsonField<FactOrigin> sizeFrom = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether anything backs it up. Nothing does today: "Backups: none".
         *
         * @param backedUp the value
         * @return this builder
         */
        public Builder backedUp(Boolean backedUp) {
            this.backedUp = backedUp;
            return this;
        }

        /**
         * The {@code declared_in} property.
         *
         * @param declaredIn the value
         * @return this builder
         */
        public Builder declaredIn(FactOrigin declaredIn) {
            this.declaredIn = declaredIn;
            return this;
        }

        /**
         * The {@code mount_path} property.
         *
         * @param mountPath the value
         * @return this builder
         */
        public Builder mountPath(String mountPath) {
            this.mountPath = mountPath;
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
         * The {@code part} property.
         *
         * @param part the value
         * @return this builder
         */
        public Builder part(String part) {
            this.part = part;
            return this;
        }

        /**
         * The {@code size} property.
         *
         * @param size the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder size(String size) {
            this.size = JsonField.ofNullable(size);
            return this;
        }

        /**
         * The {@code size_from} property.
         *
         * @param sizeFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sizeFrom(FactOrigin sizeFrom) {
            this.sizeFrom = JsonField.ofNullable(sizeFrom);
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
         * The {@code ArchVolume}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchVolume build() {
            Utils.checkRequired(backedUp, "backed_up");
            Utils.checkRequired(declaredIn, "declared_in");
            Utils.checkRequired(mountPath, "mount_path");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(part, "part");
            return new ArchVolume(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchVolume}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchVolume fromJson(String json) {
        return Utils.parse(json, ArchVolume.class);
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
