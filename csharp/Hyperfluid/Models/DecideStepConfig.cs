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
/// A rows-mode decide step added after a document pipeline's text extraction.
/// </summary>
public sealed partial record DecideStepConfig
{
    /// <summary>
    /// Cap on the row content sent as the decision state, in characters.
    /// </summary>
    [JsonPropertyName("max_content_chars")]
    public long? MaxContentChars { get; init; }

    /// <summary>
    /// System One questions keyed by question id <c>[a-z0-9_]{1,32}</c>.
    /// </summary>
    [JsonPropertyName("questions")]
    public required IReadOnlyDictionary<string, SystemOneQuestion> Questions { get; init; }

    /// <summary>
    /// Id of a <c>choice</c> question whose label becomes the row's category, so a
    /// category router downstream files the document by it.
    /// </summary>
    [JsonPropertyName("route_by")]
    public string? RouteBy { get; init; }

    /// <summary>
    /// Per-model gateway URL <c>&lt;gw&gt;/v1/organizations/&lt;org&gt;/(models|shared-models)/&lt;model&gt;</c>.
    /// The operator mints the pipeline's gateway key for it.
    /// </summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DecideStepConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxContentChars, other.MaxContentChars)
        && global::Hyperfluid.Equality.Equal(Questions, other.Questions)
        && global::Hyperfluid.Equality.Equal(RouteBy, other.RouteBy)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxContentChars));
        hash.Add(global::Hyperfluid.Equality.Hash(Questions));
        hash.Add(global::Hyperfluid.Equality.Hash(RouteBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
