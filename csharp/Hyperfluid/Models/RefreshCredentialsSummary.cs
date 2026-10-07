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
/// Summary returned by <c>PipelineCrdPublisher::refresh_pipeline_credentials</c>.
/// Lists which backing source (<c>legacy</c> per-DataDock Vault, <c>shared_rgw</c> per-Org
/// RGW) supplied creds for each S3 connection that was rewritten.
/// </summary>
public sealed partial record RefreshCredentialsSummary
{
    /// <summary>The <c>pipeline_id</c> property.</summary>
    [JsonPropertyName("pipeline_id")]
    public required Guid PipelineId { get; init; }

    /// <summary>The <c>refreshed_at</c> property.</summary>
    [JsonPropertyName("refreshed_at")]
    public required DateTimeOffset RefreshedAt { get; init; }

    /// <summary>
    /// Backing source per refreshed S3 connection. Values are <c>"legacy"</c> or
    /// <c>"shared_rgw"</c>. Duplicates are kept so callers can see one entry per
    /// connection that was patched.
    /// </summary>
    [JsonPropertyName("sources")]
    public required IReadOnlyList<string> Sources { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RefreshCredentialsSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PipelineId, other.PipelineId)
        && global::Hyperfluid.Equality.Equal(RefreshedAt, other.RefreshedAt)
        && global::Hyperfluid.Equality.Equal(Sources, other.Sources)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PipelineId));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Sources));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
