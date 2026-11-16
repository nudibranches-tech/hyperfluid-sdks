// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PrRequest</c> object.</summary>
public sealed partial record PrRequest
{
    /// <summary>
    /// Push even though the clone's <c>origin</c> is not the repository registered
    /// for this directory (a reused folder, or a deliberate repoint such as a
    /// fork). Without it such a push answers 409 <c>origin_mismatch</c>, with the real
    /// origin in <c>fields[1]</c>; resend with <c>true</c> only after the user confirmed
    /// that origin. Local commits never need it.
    /// </summary>
    [JsonPropertyName("allow_origin_mismatch")]
    public bool? AllowOriginMismatch { get; init; }

    /// <summary>The <c>body</c> property.</summary>
    [JsonPropertyName("body")]
    public string? Body { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PrRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowOriginMismatch, other.AllowOriginMismatch)
        && global::Hyperfluid.Equality.Equal(Body, other.Body)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowOriginMismatch));
        hash.Add(global::Hyperfluid.Equality.Hash(Body));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
