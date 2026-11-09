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
/// One digest's detail, as embedded in a <c>WorkloadDetail</c> or returned
/// standalone from <c>GET /images/{digest}</c>.
/// </summary>
public sealed partial record ImageScanDetail
{
    /// <summary>The <c>counts</c> property.</summary>
    [JsonPropertyName("counts")]
    public required VulnerabilityCounts Counts { get; init; }

    /// <summary>
    /// Highest CVSS score among the stored findings.
    /// </summary>
    [JsonPropertyName("cvss_max")]
    public double? CvssMax { get; init; }

    /// <summary>The <c>digest</c> property.</summary>
    [JsonPropertyName("digest")]
    public required string Digest { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>The <c>findings</c> property.</summary>
    [JsonPropertyName("findings")]
    public IReadOnlyList<Finding>? Findings { get; init; }

    /// <summary>The <c>findings_truncated</c> property.</summary>
    [JsonPropertyName("findings_truncated")]
    public required bool FindingsTruncated { get; init; }

    /// <summary>The <c>fixable</c> property.</summary>
    [JsonPropertyName("fixable")]
    public required FixableCounts Fixable { get; init; }

    /// <summary>The <c>image_ref</c> property.</summary>
    [JsonPropertyName("image_ref")]
    public required string ImageRef { get; init; }

    /// <summary>The <c>running_in</c> property.</summary>
    [JsonPropertyName("running_in")]
    public required IReadOnlyList<WorkloadRef> RunningIn { get; init; }

    /// <summary>The <c>scan_state</c> property.</summary>
    [JsonPropertyName("scan_state")]
    public required ScanState ScanState { get; init; }

    /// <summary>The <c>scanned_at</c> property.</summary>
    [JsonPropertyName("scanned_at")]
    public DateTimeOffset? ScannedAt { get; init; }

    /// <summary>
    /// <c>trivy</c> | <c>grype</c> — the backend of the last scan (ADR-0055 §4).
    /// </summary>
    [JsonPropertyName("scanner")]
    public string? Scanner { get; init; }

    /// <summary>The <c>scanner_version</c> property.</summary>
    [JsonPropertyName("scanner_version")]
    public string? ScannerVersion { get; init; }

    /// <summary>The <c>severity_max</c> property.</summary>
    [JsonPropertyName("severity_max")]
    public string? SeverityMax { get; init; }

    /// <summary>The <c>shared_from_registry_scan</c> property.</summary>
    [JsonPropertyName("shared_from_registry_scan")]
    public bool? SharedFromRegistryScan { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required ScanStatus Status { get; init; }

    /// <summary>The <c>trigger</c> property.</summary>
    [JsonPropertyName("trigger")]
    public required WorkloadScanTrigger Trigger { get; init; }

    /// <summary>The <c>vuln_db_updated_at</c> property.</summary>
    [JsonPropertyName("vuln_db_updated_at")]
    public DateTimeOffset? VulnDbUpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ImageScanDetail? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(CvssMax, other.CvssMax)
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Findings, other.Findings)
        && global::Hyperfluid.Equality.Equal(FindingsTruncated, other.FindingsTruncated)
        && global::Hyperfluid.Equality.Equal(Fixable, other.Fixable)
        && global::Hyperfluid.Equality.Equal(ImageRef, other.ImageRef)
        && global::Hyperfluid.Equality.Equal(RunningIn, other.RunningIn)
        && global::Hyperfluid.Equality.Equal(ScanState, other.ScanState)
        && global::Hyperfluid.Equality.Equal(ScannedAt, other.ScannedAt)
        && global::Hyperfluid.Equality.Equal(Scanner, other.Scanner)
        && global::Hyperfluid.Equality.Equal(ScannerVersion, other.ScannerVersion)
        && global::Hyperfluid.Equality.Equal(SeverityMax, other.SeverityMax)
        && global::Hyperfluid.Equality.Equal(SharedFromRegistryScan, other.SharedFromRegistryScan)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Trigger, other.Trigger)
        && global::Hyperfluid.Equality.Equal(VulnDbUpdatedAt, other.VulnDbUpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(CvssMax));
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Findings));
        hash.Add(global::Hyperfluid.Equality.Hash(FindingsTruncated));
        hash.Add(global::Hyperfluid.Equality.Hash(Fixable));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRef));
        hash.Add(global::Hyperfluid.Equality.Hash(RunningIn));
        hash.Add(global::Hyperfluid.Equality.Hash(ScanState));
        hash.Add(global::Hyperfluid.Equality.Hash(ScannedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Scanner));
        hash.Add(global::Hyperfluid.Equality.Hash(ScannerVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(SeverityMax));
        hash.Add(global::Hyperfluid.Equality.Hash(SharedFromRegistryScan));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Trigger));
        hash.Add(global::Hyperfluid.Equality.Hash(VulnDbUpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
