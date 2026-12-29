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
/// A rename, merge or delete of tags on every resource the caller may edit.
/// </summary>
public sealed partial record TagRewriteRequest
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required TagRewriteAction Action { get; init; }

    /// <summary>
    /// Count what would change without writing anything.
    /// </summary>
    [JsonPropertyName("dry_run")]
    public bool? DryRun { get; init; }

    /// <summary>
    /// The tags to replace: one for a rename or a delete, 2 to 20 for a merge.
    /// Any stored tag, whatever the tag rule says of it.
    /// </summary>
    [JsonPropertyName("from")]
    public required IReadOnlyList<string> From { get; init; }

    /// <summary>
    /// The tag put in their place: required for a rename (different from
    /// <c>from</c>) and a merge (it may be one of <c>from</c>), absent for a delete. It
    /// must pass the tag rule, reserved forms included.
    /// </summary>
    [JsonPropertyName("to")]
    public string? To { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TagRewriteRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(DryRun, other.DryRun)
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(DryRun));
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
