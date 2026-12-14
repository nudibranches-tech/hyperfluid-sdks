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
/// <c>POST releases/{release_id}/sign-off</c>: the failing Examples the sign-off accepts; every one that
/// fails on Staging must be listed (409 <c>failing_not_accepted</c>). Every Example no Staging check ran
/// must be listed in <c>accepted_unchecked</c> (409 <c>unchecked_examples</c>, followed by their ids).
/// </summary>
public sealed partial record SignOffRequest
{
    /// <summary>The <c>accept_failing</c> property.</summary>
    [JsonPropertyName("accept_failing")]
    public IReadOnlyList<string>? AcceptFailing { get; init; }

    /// <summary>The <c>accepted_unchecked</c> property.</summary>
    [JsonPropertyName("accepted_unchecked")]
    public IReadOnlyList<string>? AcceptedUnchecked { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SignOffRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcceptFailing, other.AcceptFailing)
        && global::Hyperfluid.Equality.Equal(AcceptedUnchecked, other.AcceptedUnchecked)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptFailing));
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedUnchecked));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
