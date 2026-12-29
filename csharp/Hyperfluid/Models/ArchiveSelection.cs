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
/// The objects a person picked in one folder, exported as one zip. Zip entry names are the keys minus <c>base_prefix</c>, so a picked folder
/// keeps its tree.
/// </summary>
public sealed partial record ArchiveSelection
{
    /// <summary>
    /// The folder the person is in: <c>""</c> or a value ending in <c>/</c>.
    /// </summary>
    [JsonPropertyName("base_prefix")]
    public required string BasePrefix { get; init; }

    /// <summary>
    /// Objects, each under <c>base_prefix</c>.
    /// </summary>
    [JsonPropertyName("keys")]
    public IReadOnlyList<string>? Keys { get; init; }

    /// <summary>
    /// Folders, each under <c>base_prefix</c> and ending in <c>/</c>.
    /// </summary>
    [JsonPropertyName("prefixes")]
    public IReadOnlyList<string>? Prefixes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchiveSelection? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BasePrefix, other.BasePrefix)
        && global::Hyperfluid.Equality.Equal(Keys, other.Keys)
        && global::Hyperfluid.Equality.Equal(Prefixes, other.Prefixes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BasePrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Keys));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefixes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
