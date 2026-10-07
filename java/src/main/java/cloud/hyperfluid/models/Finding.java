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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Finding {
    @JsonProperty("fixed_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fixedVersion = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("installed_version")
    private String installedVersion;

    @JsonProperty("pkg_name")
    private String pkgName;

    @JsonProperty("primary_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> primaryUrl = JsonField.missing();

    @JsonProperty("severity")
    private String severity;

    @JsonProperty("target")
    private String target;

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Finding() {}

    private Finding(Builder builder) {
        this.fixedVersion = builder.fixedVersion;
        this.id = builder.id;
        this.installedVersion = builder.installedVersion;
        this.pkgName = builder.pkgName;
        this.primaryUrl = builder.primaryUrl;
        this.severity = builder.severity;
        this.target = builder.target;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Finding}.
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
        builder.fixedVersion = fixedVersion;
        builder.id = id;
        builder.installedVersion = installedVersion;
        builder.pkgName = pkgName;
        builder.primaryUrl = primaryUrl;
        builder.severity = severity;
        builder.target = target;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code fixed_version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fixedVersion() {
        return fixedVersion.asOptional();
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
     * The {@code installed_version} property.
     *
     * @return the value, never null
     */
    public String installedVersion() {
        return Utils.required(installedVersion, "installed_version");
    }

    /**
     * The {@code pkg_name} property.
     *
     * @return the value, never null
     */
    public String pkgName() {
        return Utils.required(pkgName, "pkg_name");
    }

    /**
     * The {@code primary_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> primaryUrl() {
        return primaryUrl.asOptional();
    }

    /**
     * The {@code severity} property.
     *
     * @return the value, never null
     */
    public String severity() {
        return Utils.required(severity, "severity");
    }

    /**
     * The {@code target} property.
     *
     * @return the value, never null
     */
    public String target() {
        return Utils.required(target, "target");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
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
        Finding that = (Finding) o;
        return Objects.equals(fixedVersion, that.fixedVersion)
                && Objects.equals(id, that.id)
                && Objects.equals(installedVersion, that.installedVersion)
                && Objects.equals(pkgName, that.pkgName)
                && Objects.equals(primaryUrl, that.primaryUrl)
                && Objects.equals(severity, that.severity)
                && Objects.equals(target, that.target)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                fixedVersion,
                id,
                installedVersion,
                pkgName,
                primaryUrl,
                severity,
                target,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Finding{"
                + "fixedVersion="
                + fixedVersion
                + ", id="
                + id
                + ", installedVersion="
                + installedVersion
                + ", pkgName="
                + pkgName
                + ", primaryUrl="
                + primaryUrl
                + ", severity="
                + severity
                + ", target="
                + target
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Finding}. */
    public static final class Builder {
        private JsonField<String> fixedVersion = JsonField.missing();
        private String id;
        private String installedVersion;
        private String pkgName;
        private JsonField<String> primaryUrl = JsonField.missing();
        private String severity;
        private String target;
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code fixed_version} property.
         *
         * @param fixedVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fixedVersion(String fixedVersion) {
            this.fixedVersion = JsonField.ofNullable(fixedVersion);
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
         * The {@code installed_version} property.
         *
         * @param installedVersion the value
         * @return this builder
         */
        public Builder installedVersion(String installedVersion) {
            this.installedVersion = installedVersion;
            return this;
        }

        /**
         * The {@code pkg_name} property.
         *
         * @param pkgName the value
         * @return this builder
         */
        public Builder pkgName(String pkgName) {
            this.pkgName = pkgName;
            return this;
        }

        /**
         * The {@code primary_url} property.
         *
         * @param primaryUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder primaryUrl(String primaryUrl) {
            this.primaryUrl = JsonField.ofNullable(primaryUrl);
            return this;
        }

        /**
         * The {@code severity} property.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(String severity) {
            this.severity = severity;
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value
         * @return this builder
         */
        public Builder target(String target) {
            this.target = target;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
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
         * The {@code Finding}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Finding build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(installedVersion, "installed_version");
            Utils.checkRequired(pkgName, "pkg_name");
            Utils.checkRequired(severity, "severity");
            Utils.checkRequired(target, "target");
            return new Finding(this);
        }
    }

    /**
     * Parse {@code json} as {@code Finding}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Finding fromJson(String json) {
        return Utils.parse(json, Finding.class);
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
