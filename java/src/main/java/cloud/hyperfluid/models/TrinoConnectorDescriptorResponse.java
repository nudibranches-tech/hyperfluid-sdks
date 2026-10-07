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
 * One connector the platform can provision from user-supplied credentials.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrinoConnectorDescriptorResponse {
    @JsonProperty("catalog_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DataDockCatalogKind> catalogKind = JsonField.missing();

    @JsonProperty("connector_kind")
    private String connectorKind;

    @JsonProperty("docs_url")
    private String docsUrl;

    @JsonProperty("family")
    private String family;

    @JsonProperty("params_schema")
    private Object paramsSchema;

    @JsonProperty("supports_managed_credentials")
    private Boolean supportsManagedCredentials;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrinoConnectorDescriptorResponse() {}

    private TrinoConnectorDescriptorResponse(Builder builder) {
        this.catalogKind = builder.catalogKind;
        this.connectorKind = builder.connectorKind;
        this.docsUrl = builder.docsUrl;
        this.family = builder.family;
        this.paramsSchema = builder.paramsSchema;
        this.supportsManagedCredentials = builder.supportsManagedCredentials;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrinoConnectorDescriptorResponse}.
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
        builder.catalogKind = catalogKind;
        builder.connectorKind = connectorKind;
        builder.docsUrl = docsUrl;
        builder.family = family;
        builder.paramsSchema = paramsSchema;
        builder.supportsManagedCredentials = supportsManagedCredentials;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalog_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DataDockCatalogKind> catalogKind() {
        return catalogKind.asOptional();
    }

    /**
     * The Trino connector id — <code>mysql</code>, <code>postgresql</code>, … Also the <code>kind
     * </code> string a catalog reports, and the URL segment of its detail page.
     *
     * @return the value, never null
     */
    public String connectorKind() {
        return Utils.required(connectorKind, "connector_kind");
    }

    /**
     * The documentation page these property names were read off, for the Trino version actually
     * deployed.
     *
     * @return the value, never null
     */
    public String docsUrl() {
        return Utils.required(docsUrl, "docs_url");
    }

    /**
     * Coarse grouping for the connector picker: <code>jdbc</code>, <code>lakehouse</code>, <code>
     * nosql</code>, <code>streaming</code>.
     *
     * @return the value, never null
     */
    public String family() {
        return Utils.required(family, "family");
    }

    /**
     * JSON Schema of the credential bundle, in the shape the console's existing schema-driven form
     * renderer consumes: <code>{properties, required}</code> with <code>title</code>, <code>
     * description</code>, <code>default</code> and <code>format</code> per property. <code>
     * format: "password"</code> marks a value that must be entered masked and never rendered back;
     * <code>format: "textarea"</code> a multi-line one.
     *
     * @return the value, never null
     */
    public Object paramsSchema() {
        return Utils.required(paramsSchema, "params_schema");
    }

    /**
     * Whether this connector can also be backed by a Hyperfluid-managed instance instead of
     * user-supplied credentials. True only for <code>postgresql</code> today (the DBaaS viewer-user
     * path).
     *
     * <p>The console offers a managed/external choice from this, rather than from a hardcoded
     * <code>kind === "Postgresql"</code>: with the literal, the next connector added by epic #3559
     * would open on a "Managed instance" tab that renders nothing.
     *
     * @return the value, never null
     */
    public Boolean supportsManagedCredentials() {
        return Utils.required(supportsManagedCredentials, "supports_managed_credentials");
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
        TrinoConnectorDescriptorResponse that = (TrinoConnectorDescriptorResponse) o;
        return Objects.equals(catalogKind, that.catalogKind)
                && Objects.equals(connectorKind, that.connectorKind)
                && Objects.equals(docsUrl, that.docsUrl)
                && Objects.equals(family, that.family)
                && Objects.equals(paramsSchema, that.paramsSchema)
                && Objects.equals(supportsManagedCredentials, that.supportsManagedCredentials)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                catalogKind,
                connectorKind,
                docsUrl,
                family,
                paramsSchema,
                supportsManagedCredentials,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TrinoConnectorDescriptorResponse{"
                + "catalogKind="
                + catalogKind
                + ", connectorKind="
                + connectorKind
                + ", docsUrl="
                + docsUrl
                + ", family="
                + family
                + ", paramsSchema="
                + paramsSchema
                + ", supportsManagedCredentials="
                + supportsManagedCredentials
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrinoConnectorDescriptorResponse}. */
    public static final class Builder {
        private JsonField<DataDockCatalogKind> catalogKind = JsonField.missing();
        private String connectorKind;
        private String docsUrl;
        private String family;
        private Object paramsSchema;
        private Boolean supportsManagedCredentials;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalog_kind} property.
         *
         * @param catalogKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder catalogKind(DataDockCatalogKind catalogKind) {
            this.catalogKind = JsonField.ofNullable(catalogKind);
            return this;
        }

        /**
         * The Trino connector id — <code>mysql</code>, <code>postgresql</code>, … Also the <code>
         * kind</code> string a catalog reports, and the URL segment of its detail page.
         *
         * @param connectorKind the value
         * @return this builder
         */
        public Builder connectorKind(String connectorKind) {
            this.connectorKind = connectorKind;
            return this;
        }

        /**
         * The documentation page these property names were read off, for the Trino version actually
         * deployed.
         *
         * @param docsUrl the value
         * @return this builder
         */
        public Builder docsUrl(String docsUrl) {
            this.docsUrl = docsUrl;
            return this;
        }

        /**
         * Coarse grouping for the connector picker: <code>jdbc</code>, <code>lakehouse</code>,
         * <code>nosql</code>, <code>streaming</code>.
         *
         * @param family the value
         * @return this builder
         */
        public Builder family(String family) {
            this.family = family;
            return this;
        }

        /**
         * JSON Schema of the credential bundle, in the shape the console's existing schema-driven
         * form renderer consumes: <code>{properties, required}</code> with <code>title</code>,
         * <code>description</code>, <code>default</code> and <code>format</code> per property.
         * <code>format: "password"</code> marks a value that must be entered masked and never
         * rendered back; <code>format: "textarea"</code> a multi-line one.
         *
         * @param paramsSchema the value
         * @return this builder
         */
        public Builder paramsSchema(Object paramsSchema) {
            this.paramsSchema = paramsSchema;
            return this;
        }

        /**
         * Whether this connector can also be backed by a Hyperfluid-managed instance instead of
         * user-supplied credentials. True only for <code>postgresql</code> today (the DBaaS
         * viewer-user path).
         *
         * <p>The console offers a managed/external choice from this, rather than from a hardcoded
         * <code>kind === "Postgresql"</code>: with the literal, the next connector added by epic
         * #3559 would open on a "Managed instance" tab that renders nothing.
         *
         * @param supportsManagedCredentials the value
         * @return this builder
         */
        public Builder supportsManagedCredentials(Boolean supportsManagedCredentials) {
            this.supportsManagedCredentials = supportsManagedCredentials;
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
         * The {@code TrinoConnectorDescriptorResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrinoConnectorDescriptorResponse build() {
            Utils.checkRequired(connectorKind, "connector_kind");
            Utils.checkRequired(docsUrl, "docs_url");
            Utils.checkRequired(family, "family");
            Utils.checkRequired(paramsSchema, "params_schema");
            Utils.checkRequired(supportsManagedCredentials, "supports_managed_credentials");
            return new TrinoConnectorDescriptorResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrinoConnectorDescriptorResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TrinoConnectorDescriptorResponse fromJson(String json) {
        return Utils.parse(json, TrinoConnectorDescriptorResponse.class);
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
