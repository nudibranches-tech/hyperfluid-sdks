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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A cut declaration (#5723): the object the cut was written to, who owns the cut, and why. The cut
 * is what the operator reconciles into a closed path.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EdgeCut {
    @JsonProperty("cut_at")
    private OffsetDateTime cutAt;

    @JsonProperty("cut_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cutBy = JsonField.missing();

    @JsonProperty("declaration")
    private DeclaredBy declaration;

    @JsonProperty("owner")
    private CutOwner owner;

    @JsonProperty("reason")
    private String reason;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EdgeCut() {}

    private EdgeCut(Builder builder) {
        this.cutAt = builder.cutAt;
        this.cutBy = builder.cutBy;
        this.declaration = builder.declaration;
        this.owner = builder.owner;
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EdgeCut}.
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
        builder.cutAt = cutAt;
        builder.cutBy = cutBy;
        builder.declaration = declaration;
        builder.owner = owner;
        builder.reason = reason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cut_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime cutAt() {
        return Utils.required(cutAt, "cut_at");
    }

    /**
     * Who cut it, for a cut the organization owns. A platform cut does not name the administrator
     * to the organization.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cutBy() {
        return cutBy.asOptional();
    }

    /**
     * The {@code declaration} property.
     *
     * @return the value, never null
     */
    public DeclaredBy declaration() {
        return Utils.required(declaration, "declaration");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, never null
     */
    public CutOwner owner() {
        return Utils.required(owner, "owner");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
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
        EdgeCut that = (EdgeCut) o;
        return Objects.equals(cutAt, that.cutAt)
                && Objects.equals(cutBy, that.cutBy)
                && Objects.equals(declaration, that.declaration)
                && Objects.equals(owner, that.owner)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cutAt, cutBy, declaration, owner, reason, additionalProperties);
    }

    @Override
    public String toString() {
        return "EdgeCut{"
                + "cutAt="
                + cutAt
                + ", cutBy="
                + cutBy
                + ", declaration="
                + declaration
                + ", owner="
                + owner
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EdgeCut}. */
    public static final class Builder {
        private OffsetDateTime cutAt;
        private JsonField<String> cutBy = JsonField.missing();
        private DeclaredBy declaration;
        private CutOwner owner;
        private String reason;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cut_at} property.
         *
         * @param cutAt the value
         * @return this builder
         */
        public Builder cutAt(OffsetDateTime cutAt) {
            this.cutAt = cutAt;
            return this;
        }

        /**
         * Who cut it, for a cut the organization owns. A platform cut does not name the
         * administrator to the organization.
         *
         * @param cutBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cutBy(String cutBy) {
            this.cutBy = JsonField.ofNullable(cutBy);
            return this;
        }

        /**
         * The {@code declaration} property.
         *
         * @param declaration the value
         * @return this builder
         */
        public Builder declaration(DeclaredBy declaration) {
            this.declaration = declaration;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(CutOwner owner) {
            this.owner = owner;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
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
         * The {@code EdgeCut}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EdgeCut build() {
            Utils.checkRequired(cutAt, "cut_at");
            Utils.checkRequired(declaration, "declaration");
            Utils.checkRequired(owner, "owner");
            Utils.checkRequired(reason, "reason");
            return new EdgeCut(this);
        }
    }

    /**
     * Parse {@code json} as {@code EdgeCut}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EdgeCut fromJson(String json) {
        return Utils.parse(json, EdgeCut.class);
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
