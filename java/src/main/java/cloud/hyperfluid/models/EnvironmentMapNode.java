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
 * One service node in the environment map — a linkable resource of a known kind.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EnvironmentMapNode {
    @JsonProperty("exposed")
    private Boolean exposed;

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> id = JsonField.missing();

    @JsonProperty("kind")
    private ServiceLinkKind kind;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EnvironmentMapNode() {}

    private EnvironmentMapNode(Builder builder) {
        this.exposed = builder.exposed;
        this.id = builder.id;
        this.kind = builder.kind;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EnvironmentMapNode}.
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
        builder.exposed = exposed;
        builder.id = id;
        builder.kind = kind;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the service has an internet-facing endpoint (public ingress / external endpoint), so
     * the map can flag it.
     *
     * @return the value, never null
     */
    public Boolean exposed() {
        return Utils.required(exposed, "exposed");
    }

    /**
     * The resource's console id, so the UI can deep-link to its detail page. <code>null</code> for
     * a workstation the caller does not own: its name is public to the environment (the link's own
     * name carries it), the page is not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> id() {
        return id.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ServiceLinkKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The resource's slug (matches the operator's pod selector).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        EnvironmentMapNode that = (EnvironmentMapNode) o;
        return Objects.equals(exposed, that.exposed)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exposed, id, kind, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "EnvironmentMapNode{"
                + "exposed="
                + exposed
                + ", id="
                + id
                + ", kind="
                + kind
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EnvironmentMapNode}. */
    public static final class Builder {
        private Boolean exposed;
        private JsonField<UUID> id = JsonField.missing();
        private ServiceLinkKind kind;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the service has an internet-facing endpoint (public ingress / external endpoint),
         * so the map can flag it.
         *
         * @param exposed the value
         * @return this builder
         */
        public Builder exposed(Boolean exposed) {
            this.exposed = exposed;
            return this;
        }

        /**
         * The resource's console id, so the UI can deep-link to its detail page. <code>null</code>
         * for a workstation the caller does not own: its name is public to the environment (the
         * link's own name carries it), the page is not.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ServiceLinkKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The resource's slug (matches the operator's pod selector).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code EnvironmentMapNode}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EnvironmentMapNode build() {
            Utils.checkRequired(exposed, "exposed");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new EnvironmentMapNode(this);
        }
    }

    /**
     * Parse {@code json} as {@code EnvironmentMapNode}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EnvironmentMapNode fromJson(String json) {
        return Utils.parse(json, EnvironmentMapNode.class);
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
