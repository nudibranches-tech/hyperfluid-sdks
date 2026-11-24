// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamDocumentResponse</c> object.</summary>
public sealed partial record RedTeamDocumentResponse
{
    /// <summary>
    /// The scrubbed document. Markdown for the rendered kinds, JSON text for
    /// the raw kinds; render as untrusted text.
    /// </summary>
    [JsonPropertyName("body")]
    public required string Body { get; init; }

    /// <summary>The <c>bytes</c> property.</summary>
    [JsonPropertyName("bytes")]
    public required int Bytes { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required DocumentKind Kind { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public required Guid RunId { get; init; }

    /// <summary>The <c>sha256</c> property.</summary>
    [JsonPropertyName("sha256")]
    public required string Sha256 { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamDocumentResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Body, other.Body)
        && global::Hyperfluid.Equality.Equal(Bytes, other.Bytes)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(Sha256, other.Sha256)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Body));
        hash.Add(global::Hyperfluid.Equality.Hash(Bytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sha256));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
