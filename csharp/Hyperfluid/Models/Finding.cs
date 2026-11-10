// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One compacted finding — the shape both <c>compact_findings</c> callers (the
/// console's <c>WorkloadVulnerability</c> DTO, and any future consumer) mirror.
/// </summary>
/// <remarks>
/// The scoring fields (ADR-0055 §1) are optional on the wire: rows written
/// before they existed, and scanners that do not report them, read back as
/// <c>None</c>/empty rather than failing to deserialize.
/// </remarks>
public sealed partial record Finding
{
    /// <summary>
    /// Highest relevant CVSS base score (v4 or v3), see
    /// [<c>crate::workload_security::scan_report</c>] for the source order.
    /// </summary>
    [JsonPropertyName("cvss_score")]
    public double? CvssScore { get; init; }

    /// <summary>
    /// The vector that score came from, e.g. <c>CVSS:3.1/AV:N/AC:L/PR:N/…</c>.
    /// </summary>
    [JsonPropertyName("cvss_vector")]
    public string? CvssVector { get; init; }

    /// <summary>
    /// <c>CWE-&lt;n&gt;</c> identifiers, as the scanner reports them.
    /// </summary>
    [JsonPropertyName("cwe_ids")]
    public IReadOnlyList<string>? CweIds { get; init; }

    /// <summary>
    /// Longer free text, kept short: the RCE classifier reads it when there is
    /// no CWE (Grype).
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// FIRST EPSS probability, when the scanner reports one (Grype).
    /// </summary>
    [JsonPropertyName("epss")]
    public double? Epss { get; init; }

    /// <summary>The <c>fixed_version</c> property.</summary>
    [JsonPropertyName("fixed_version")]
    public string? FixedVersion { get; init; }

    /// <summary>
    /// <c>VulnerabilityID</c>, e.g. <c>CVE-2024-12345</c>.
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>installed_version</c> property.</summary>
    [JsonPropertyName("installed_version")]
    public required string InstalledVersion { get; init; }

    /// <summary>
    /// Known exploited, when the scanner itself says so (Grype). The console
    /// also joins its own CISA KEV copy at evaluation time.
    /// </summary>
    [JsonPropertyName("kev")]
    public bool? Kev { get; init; }

    /// <summary>The <c>pkg_name</c> property.</summary>
    [JsonPropertyName("pkg_name")]
    public required string PkgName { get; init; }

    /// <summary>The <c>primary_url</c> property.</summary>
    [JsonPropertyName("primary_url")]
    public string? PrimaryUrl { get; init; }

    /// <summary>The <c>published_at</c> property.</summary>
    [JsonPropertyName("published_at")]
    public DateTimeOffset? PublishedAt { get; init; }

    /// <summary>
    /// Canonical UPPERCASE severity token.
    /// </summary>
    [JsonPropertyName("severity")]
    public required string Severity { get; init; }

    /// <summary>
    /// The scanned <c>Target</c> (e.g. the layer or lockfile) this finding came
    /// from — the enclosing <c>Results[]</c> entry's <c>Target</c>, not per-finding.
    /// </summary>
    [JsonPropertyName("target")]
    public required string Target { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public string? Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Finding? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CvssScore, other.CvssScore)
        && global::Hyperfluid.Equality.Equal(CvssVector, other.CvssVector)
        && global::Hyperfluid.Equality.Equal(CweIds, other.CweIds)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Epss, other.Epss)
        && global::Hyperfluid.Equality.Equal(FixedVersion, other.FixedVersion)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InstalledVersion, other.InstalledVersion)
        && global::Hyperfluid.Equality.Equal(Kev, other.Kev)
        && global::Hyperfluid.Equality.Equal(PkgName, other.PkgName)
        && global::Hyperfluid.Equality.Equal(PrimaryUrl, other.PrimaryUrl)
        && global::Hyperfluid.Equality.Equal(PublishedAt, other.PublishedAt)
        && global::Hyperfluid.Equality.Equal(Severity, other.Severity)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CvssScore));
        hash.Add(global::Hyperfluid.Equality.Hash(CvssVector));
        hash.Add(global::Hyperfluid.Equality.Hash(CweIds));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Epss));
        hash.Add(global::Hyperfluid.Equality.Hash(FixedVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InstalledVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Kev));
        hash.Add(global::Hyperfluid.Equality.Hash(PkgName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrimaryUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(PublishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Severity));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
