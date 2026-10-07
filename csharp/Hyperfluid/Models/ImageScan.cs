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
/// A persisted image scan — one row per <c>(registry_id, digest)</c>. The <c>report</c>
/// is the full Trivy JSON; the read-views and the API surface only the summary
/// projection ([<c>ScanSummary</c>]).
/// </summary>
public sealed partial record ImageScan
{
    /// <summary>The <c>counts</c> property.</summary>
    [JsonPropertyName("counts")]
    public required VulnerabilityCounts Counts { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>digest</c> property.</summary>
    [JsonPropertyName("digest")]
    public required string Digest { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>registry_id</c> property.</summary>
    [JsonPropertyName("registry_id")]
    public required Guid RegistryId { get; init; }

    /// <summary>
    /// Full Trivy JSON report; <c>None</c> until published / on failure.
    /// </summary>
    [JsonPropertyName("report")]
    public JsonNode? Report { get; init; }

    /// <summary>The <c>repository</c> property.</summary>
    [JsonPropertyName("repository")]
    public required string Repository { get; init; }

    /// <summary>The <c>scanned_at</c> property.</summary>
    [JsonPropertyName("scanned_at")]
    public DateTimeOffset? ScannedAt { get; init; }

    /// <summary>The <c>scanner_version</c> property.</summary>
    [JsonPropertyName("scanner_version")]
    public string? ScannerVersion { get; init; }

    /// <summary>
    /// Most severe non-empty bucket as the canonical UPPERCASE token
    /// (<c>CRITICAL</c>/<c>HIGH</c>/…); <c>None</c> when clean or not yet scanned.
    /// </summary>
    [JsonPropertyName("severity_max")]
    public string? SeverityMax { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required ScanStatus Status { get; init; }

    /// <summary>The <c>trigger</c> property.</summary>
    [JsonPropertyName("trigger")]
    public required ScanTrigger Trigger { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ImageScan? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(RegistryId, other.RegistryId)
        && global::Hyperfluid.Equality.Equal(Report, other.Report)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(ScannedAt, other.ScannedAt)
        && global::Hyperfluid.Equality.Equal(ScannerVersion, other.ScannerVersion)
        && global::Hyperfluid.Equality.Equal(SeverityMax, other.SeverityMax)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Trigger, other.Trigger)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(RegistryId));
        hash.Add(global::Hyperfluid.Equality.Hash(Report));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(ScannedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ScannerVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(SeverityMax));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Trigger));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
