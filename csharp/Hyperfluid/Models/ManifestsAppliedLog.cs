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
/// Audit payload for <c>manifests/apply</c>: where, how many documents ended
/// each way. The documents themselves are never recorded.
/// </summary>
public sealed partial record ManifestsAppliedLog
{
    /// <summary>The <c>created</c> property.</summary>
    [JsonPropertyName("created")]
    public required int Created { get; init; }

    /// <summary>
    /// True when nothing was created, whatever the documents were.
    /// </summary>
    [JsonPropertyName("dry_run")]
    public required bool DryRun { get; init; }

    /// <summary>The <c>exists</c> property.</summary>
    [JsonPropertyName("exists")]
    public required int Exists { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>harbor_slug</c> property.</summary>
    [JsonPropertyName("harbor_slug")]
    public required string HarborSlug { get; init; }

    /// <summary>The <c>refused</c> property.</summary>
    [JsonPropertyName("refused")]
    public required int Refused { get; init; }

    /// <summary>The <c>would_create</c> property.</summary>
    [JsonPropertyName("would_create")]
    public required int WouldCreate { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManifestsAppliedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Created, other.Created)
        && global::Hyperfluid.Equality.Equal(DryRun, other.DryRun)
        && global::Hyperfluid.Equality.Equal(Exists, other.Exists)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(HarborSlug, other.HarborSlug)
        && global::Hyperfluid.Equality.Equal(Refused, other.Refused)
        && global::Hyperfluid.Equality.Equal(WouldCreate, other.WouldCreate)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Created));
        hash.Add(global::Hyperfluid.Equality.Hash(DryRun));
        hash.Add(global::Hyperfluid.Equality.Hash(Exists));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(Refused));
        hash.Add(global::Hyperfluid.Equality.Hash(WouldCreate));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
