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
/// Where the UI sends the user to see what a step saw. Filled by the server
/// from the step's stored target: the model never writes a URL.
/// </summary>
public sealed partial record EvidenceLink
{
    /// <summary>The <c>from</c> property.</summary>
    [JsonPropertyName("from")]
    public DateTimeOffset? From { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required EvidenceLinkKind Kind { get; init; }

    /// <summary>The <c>pod</c> property.</summary>
    [JsonPropertyName("pod")]
    public string? Pod { get; init; }

    /// <summary>The <c>resource</c> property.</summary>
    [JsonPropertyName("resource")]
    public required ResourceRef Resource { get; init; }

    /// <summary>The <c>search</c> property.</summary>
    [JsonPropertyName("search")]
    public string? Search { get; init; }

    /// <summary>The <c>to</c> property.</summary>
    [JsonPropertyName("to")]
    public DateTimeOffset? To { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EvidenceLink? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Pod, other.Pod)
        && global::Hyperfluid.Equality.Equal(Resource, other.Resource)
        && global::Hyperfluid.Equality.Equal(Search, other.Search)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Pod));
        hash.Add(global::Hyperfluid.Equality.Hash(Resource));
        hash.Add(global::Hyperfluid.Equality.Hash(Search));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
