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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One compacted finding — the shape both <code>compact_findings</code> callers (the console's
 * <code>WorkloadVulnerability</code> DTO, and any future consumer) mirror.
 *
 * <p>The scoring fields (ADR-0055 §1) are optional on the wire: rows written before they existed,
 * and scanners that do not report them, read back as <code>None</code>/empty rather than failing to
 * deserialize.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Finding {
    @JsonProperty("cvss_score")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> cvssScore = JsonField.missing();

    @JsonProperty("cvss_vector")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cvssVector = JsonField.missing();

    @JsonProperty("cwe_ids")
    private List<String> cweIds;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("epss")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> epss = JsonField.missing();

    @JsonProperty("fixed_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fixedVersion = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("installed_version")
    private String installedVersion;

    @JsonProperty("kev")
    private Boolean kev;

    @JsonProperty("pkg_name")
    private String pkgName;

    @JsonProperty("primary_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> primaryUrl = JsonField.missing();

    @JsonProperty("published_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> publishedAt = JsonField.missing();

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
        this.cvssScore = builder.cvssScore;
        this.cvssVector = builder.cvssVector;
        this.cweIds = Utils.copyList(builder.cweIds);
        this.description = builder.description;
        this.epss = builder.epss;
        this.fixedVersion = builder.fixedVersion;
        this.id = builder.id;
        this.installedVersion = builder.installedVersion;
        this.kev = builder.kev;
        this.pkgName = builder.pkgName;
        this.primaryUrl = builder.primaryUrl;
        this.publishedAt = builder.publishedAt;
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
        builder.cvssScore = cvssScore;
        builder.cvssVector = cvssVector;
        builder.cweIds = Utils.mutableList(cweIds);
        builder.description = description;
        builder.epss = epss;
        builder.fixedVersion = fixedVersion;
        builder.id = id;
        builder.installedVersion = installedVersion;
        builder.kev = kev;
        builder.pkgName = pkgName;
        builder.primaryUrl = primaryUrl;
        builder.publishedAt = publishedAt;
        builder.severity = severity;
        builder.target = target;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Highest relevant CVSS base score (v4 or v3), see [<code>crate::workload_security::scan_report
     * </code>] for the source order.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> cvssScore() {
        return cvssScore.asOptional();
    }

    /**
     * The vector that score came from, e.g. <code>CVSS:3.1/AV:N/AC:L/PR:N/…</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cvssVector() {
        return cvssVector.asOptional();
    }

    /**
     * <code>CWE-&lt;n&gt;</code> identifiers, as the scanner reports them.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> cweIds() {
        return Optional.ofNullable(cweIds);
    }

    /**
     * Longer free text, kept short: the RCE classifier reads it when there is no CWE (Grype).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * FIRST EPSS probability, when the scanner reports one (Grype).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> epss() {
        return epss.asOptional();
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
     * <code>VulnerabilityID</code>, e.g. <code>CVE-2024-12345</code>.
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
     * Known exploited, when the scanner itself says so (Grype). The console also joins its own CISA
     * KEV copy at evaluation time.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> kev() {
        return Optional.ofNullable(kev);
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
     * The {@code published_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> publishedAt() {
        return publishedAt.asOptional();
    }

    /**
     * Canonical UPPERCASE severity token.
     *
     * @return the value, never null
     */
    public String severity() {
        return Utils.required(severity, "severity");
    }

    /**
     * The scanned <code>Target</code> (e.g. the layer or lockfile) this finding came from — the
     * enclosing <code>Results[]</code> entry's <code>Target</code>, not per-finding.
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
        return Objects.equals(cvssScore, that.cvssScore)
                && Objects.equals(cvssVector, that.cvssVector)
                && Objects.equals(cweIds, that.cweIds)
                && Objects.equals(description, that.description)
                && Objects.equals(epss, that.epss)
                && Objects.equals(fixedVersion, that.fixedVersion)
                && Objects.equals(id, that.id)
                && Objects.equals(installedVersion, that.installedVersion)
                && Objects.equals(kev, that.kev)
                && Objects.equals(pkgName, that.pkgName)
                && Objects.equals(primaryUrl, that.primaryUrl)
                && Objects.equals(publishedAt, that.publishedAt)
                && Objects.equals(severity, that.severity)
                && Objects.equals(target, that.target)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cvssScore,
                cvssVector,
                cweIds,
                description,
                epss,
                fixedVersion,
                id,
                installedVersion,
                kev,
                pkgName,
                primaryUrl,
                publishedAt,
                severity,
                target,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Finding{"
                + "cvssScore="
                + cvssScore
                + ", cvssVector="
                + cvssVector
                + ", cweIds="
                + cweIds
                + ", description="
                + description
                + ", epss="
                + epss
                + ", fixedVersion="
                + fixedVersion
                + ", id="
                + id
                + ", installedVersion="
                + installedVersion
                + ", kev="
                + kev
                + ", pkgName="
                + pkgName
                + ", primaryUrl="
                + primaryUrl
                + ", publishedAt="
                + publishedAt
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
        private JsonField<Double> cvssScore = JsonField.missing();
        private JsonField<String> cvssVector = JsonField.missing();
        private List<String> cweIds;
        private JsonField<String> description = JsonField.missing();
        private JsonField<Double> epss = JsonField.missing();
        private JsonField<String> fixedVersion = JsonField.missing();
        private String id;
        private String installedVersion;
        private Boolean kev;
        private String pkgName;
        private JsonField<String> primaryUrl = JsonField.missing();
        private JsonField<OffsetDateTime> publishedAt = JsonField.missing();
        private String severity;
        private String target;
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Highest relevant CVSS base score (v4 or v3), see [<code>
         * crate::workload_security::scan_report</code>] for the source order.
         *
         * @param cvssScore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cvssScore(Double cvssScore) {
            this.cvssScore = JsonField.ofNullable(cvssScore);
            return this;
        }

        /**
         * The vector that score came from, e.g. <code>CVSS:3.1/AV:N/AC:L/PR:N/…</code>.
         *
         * @param cvssVector the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cvssVector(String cvssVector) {
            this.cvssVector = JsonField.ofNullable(cvssVector);
            return this;
        }

        /**
         * <code>CWE-&lt;n&gt;</code> identifiers, as the scanner reports them.
         *
         * @param cweIds the value
         * @return this builder
         */
        public Builder cweIds(List<String> cweIds) {
            this.cweIds = Utils.mutableList(cweIds);
            return this;
        }

        /**
         * Adds an item to {@code cwe_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCweIdsItem(String item) {
            if (this.cweIds == null) {
                this.cweIds = new ArrayList<>();
            }
            this.cweIds.add(item);
            return this;
        }

        /**
         * Longer free text, kept short: the RCE classifier reads it when there is no CWE (Grype).
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * FIRST EPSS probability, when the scanner reports one (Grype).
         *
         * @param epss the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder epss(Double epss) {
            this.epss = JsonField.ofNullable(epss);
            return this;
        }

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
         * <code>VulnerabilityID</code>, e.g. <code>CVE-2024-12345</code>.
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
         * Known exploited, when the scanner itself says so (Grype). The console also joins its own
         * CISA KEV copy at evaluation time.
         *
         * @param kev the value
         * @return this builder
         */
        public Builder kev(Boolean kev) {
            this.kev = kev;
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
         * The {@code published_at} property.
         *
         * @param publishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder publishedAt(OffsetDateTime publishedAt) {
            this.publishedAt = JsonField.ofNullable(publishedAt);
            return this;
        }

        /**
         * Canonical UPPERCASE severity token.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(String severity) {
            this.severity = severity;
            return this;
        }

        /**
         * The scanned <code>Target</code> (e.g. the layer or lockfile) this finding came from — the
         * enclosing <code>Results[]</code> entry's <code>Target</code>, not per-finding.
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
