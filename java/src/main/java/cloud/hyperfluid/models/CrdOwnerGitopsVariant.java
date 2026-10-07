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
 * Any ArgoCD/Flux/Helm marker detected. Deleting here is almost always pointless — the GitOps
 * reconciler will recreate the CRD on its next sync.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CrdOwnerGitopsVariant {
    @JsonProperty("kind")
    private String kind = "gitops";

    @JsonProperty("reference")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reference = JsonField.missing();

    @JsonProperty("tool")
    private String tool;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CrdOwnerGitopsVariant() {}

    private CrdOwnerGitopsVariant(Builder builder) {
        this.kind = builder.kind;
        this.reference = builder.reference;
        this.tool = builder.tool;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CrdOwnerGitopsVariant}.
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
        builder.kind = kind;
        builder.reference = reference;
        builder.tool = tool;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Best-effort app / release identifier (ArgoCD app name, Helm release name, Flux
     * kustomization). <code>None</code> if the marker is a bare <code>managed-by</code> label
     * without a qualifying annotation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reference() {
        return reference.asOptional();
    }

    /**
     * The {@code tool} property.
     *
     * @return the value, never null
     */
    public String tool() {
        return Utils.required(tool, "tool");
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
        CrdOwnerGitopsVariant that = (CrdOwnerGitopsVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(reference, that.reference)
                && Objects.equals(tool, that.tool)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, reference, tool, additionalProperties);
    }

    @Override
    public String toString() {
        return "CrdOwnerGitopsVariant{"
                + "kind="
                + kind
                + ", reference="
                + reference
                + ", tool="
                + tool
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CrdOwnerGitopsVariant}. */
    public static final class Builder {
        private String kind = "gitops";
        private JsonField<String> reference = JsonField.missing();
        private String tool;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Best-effort app / release identifier (ArgoCD app name, Helm release name, Flux
         * kustomization). <code>None</code> if the marker is a bare <code>managed-by</code> label
         * without a qualifying annotation.
         *
         * @param reference the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = JsonField.ofNullable(reference);
            return this;
        }

        /**
         * The {@code tool} property.
         *
         * @param tool the value
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = tool;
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
         * The {@code CrdOwnerGitopsVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CrdOwnerGitopsVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(tool, "tool");
            return new CrdOwnerGitopsVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code CrdOwnerGitopsVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CrdOwnerGitopsVariant fromJson(String json) {
        return Utils.parse(json, CrdOwnerGitopsVariant.class);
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
