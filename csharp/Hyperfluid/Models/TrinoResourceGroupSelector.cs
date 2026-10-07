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
/// One selector, matching a query against a group.
/// </summary>
/// <remarks>
/// Every criterion is optional and they combine with AND. A selector with no
/// criterion at all matches everything, which is what makes the catch-all
/// work — and why a user-authored one would swallow every selector after it.
/// </remarks>
public sealed partial record TrinoResourceGroupSelector
{
    /// <summary>
    /// Tags the query must carry, all of them.
    /// </summary>
    [JsonPropertyName("clientTags")]
    public IReadOnlyList<string>? ClientTags { get; init; }

    /// <summary>
    /// Dotted path of the group queries matching this selector are assigned to.
    /// </summary>
    [JsonPropertyName("group")]
    public required string Group { get; init; }

    /// <summary>
    /// <c>SELECT</c>, <c>INSERT</c>, <c>DELETE</c>, <c>DESCRIBE</c>, <c>EXPLAIN</c>, <c>DATA_DEFINITION</c>.
    /// </summary>
    [JsonPropertyName("queryType")]
    public string? QueryType { get; init; }

    /// <summary>
    /// Java regex over the client-declared source string.
    /// </summary>
    [JsonPropertyName("source")]
    public string? Source { get; init; }

    /// <summary>
    /// Java regex over the submitting principal. The only *authenticated*
    /// criterion here, and therefore the only one that is a fact rather than a
    /// claim: <c>source</c> and <c>client_tags</c> are set by the caller.
    /// </summary>
    [JsonPropertyName("user")]
    public string? User { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TrinoResourceGroupSelector? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientTags, other.ClientTags)
        && global::Hyperfluid.Equality.Equal(Group, other.Group)
        && global::Hyperfluid.Equality.Equal(QueryType, other.QueryType)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(User, other.User)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientTags));
        hash.Add(global::Hyperfluid.Equality.Hash(Group));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryType));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(User));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
