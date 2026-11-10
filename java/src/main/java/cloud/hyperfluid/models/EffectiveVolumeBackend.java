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
 * The backend a volume sits on, as a read DTO shows it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EffectiveVolumeBackend {
    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("id")
    private String id;

    @JsonProperty("revoked")
    private Boolean revoked;

    @JsonProperty("source")
    private ResolutionSource source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EffectiveVolumeBackend() {}

    private EffectiveVolumeBackend(Builder builder) {
        this.displayName = builder.displayName;
        this.id = builder.id;
        this.revoked = builder.revoked;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EffectiveVolumeBackend}.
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
        builder.displayName = displayName;
        builder.id = id;
        builder.revoked = revoked;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The backend's display name; its id when the backend no longer exists.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * The backend id (<code>VolumeBackend</code> name).
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Under <code>Enforced</code>, the backend is no longer granted to this harbor (or no longer
     * exists): the volume keeps working, but no new volume may be placed there.
     *
     * @return the value, never null
     */
    public Boolean revoked() {
        return Utils.required(revoked, "revoked");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public ResolutionSource source() {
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
        EffectiveVolumeBackend that = (EffectiveVolumeBackend) o;
        return Objects.equals(displayName, that.displayName)
                && Objects.equals(id, that.id)
                && Objects.equals(revoked, that.revoked)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(displayName, id, revoked, source, additionalProperties);
    }

    @Override
    public String toString() {
        return "EffectiveVolumeBackend{"
                + "displayName="
                + displayName
                + ", id="
                + id
                + ", revoked="
                + revoked
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EffectiveVolumeBackend}. */
    public static final class Builder {
        private String displayName;
        private String id;
        private Boolean revoked;
        private ResolutionSource source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The backend's display name; its id when the backend no longer exists.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * The backend id (<code>VolumeBackend</code> name).
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Under <code>Enforced</code>, the backend is no longer granted to this harbor (or no
         * longer exists): the volume keeps working, but no new volume may be placed there.
         *
         * @param revoked the value
         * @return this builder
         */
        public Builder revoked(Boolean revoked) {
            this.revoked = revoked;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(ResolutionSource source) {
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
         * The {@code EffectiveVolumeBackend}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EffectiveVolumeBackend build() {
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(revoked, "revoked");
            Utils.checkRequired(source, "source");
            return new EffectiveVolumeBackend(this);
        }
    }

    /**
     * Parse {@code json} as {@code EffectiveVolumeBackend}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EffectiveVolumeBackend fromJson(String json) {
        return Utils.parse(json, EffectiveVolumeBackend.class);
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
