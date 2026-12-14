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
/// The notes of a release (ADR-0060 D13.5), drafted from the Spec deltas of the Changes it
/// carries, never from commit messages; editable, outside <c>content_hash</c>.
/// </summary>
public sealed partial record ReleaseNotes
{
    /// <summary>
    /// Items modified.
    /// </summary>
    [JsonPropertyName("changed")]
    public required IReadOnlyList<Line> Changed { get; init; }

    /// <summary>
    /// What the release does to the data, from the migration ledger, in words (editable).
    /// </summary>
    [JsonPropertyName("database")]
    public required string Database { get; init; }

    /// <summary>
    /// What <c>describe</c> Changes wrote into the Spec of what was already built: never New, since
    /// users already had it (UX revision 9.8). Absent in notes kept before it existed.
    /// </summary>
    [JsonPropertyName("described")]
    public IReadOnlyList<Line>? Described { get; init; }

    /// <summary>
    /// The Examples <c>fix</c> Changes made pass.
    /// </summary>
    [JsonPropertyName("fixed")]
    public required IReadOnlyList<Line> Fixed { get; init; }

    /// <summary>
    /// What each Change's author wants users to know.
    /// </summary>
    [JsonPropertyName("for_users")]
    public required IReadOnlyList<Line> ForUsers { get; init; }

    /// <summary>
    /// The migrations the release runs, by file name: empty for none. Absent in notes recorded
    /// before it was kept, which read "not recorded", never "no migration".
    /// </summary>
    [JsonPropertyName("migrations")]
    public IReadOnlyList<string>? Migrations { get; init; }

    /// <summary>
    /// Needs and Screens added by <c>feature</c> Changes.
    /// </summary>
    [JsonPropertyName("new")]
    public required IReadOnlyList<Line> New { get; init; }

    /// <summary>The <c>requirements</c> property.</summary>
    [JsonPropertyName("requirements")]
    public required RequirementsTally Requirements { get; init; }

    /// <summary>
    /// <c>revert</c> Changes.
    /// </summary>
    [JsonPropertyName("withdrawn")]
    public required IReadOnlyList<Line> Withdrawn { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ReleaseNotes? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Changed, other.Changed)
        && global::Hyperfluid.Equality.Equal(Database, other.Database)
        && global::Hyperfluid.Equality.Equal(Described, other.Described)
        && global::Hyperfluid.Equality.Equal(Fixed, other.Fixed)
        && global::Hyperfluid.Equality.Equal(ForUsers, other.ForUsers)
        && global::Hyperfluid.Equality.Equal(Migrations, other.Migrations)
        && global::Hyperfluid.Equality.Equal(New, other.New)
        && global::Hyperfluid.Equality.Equal(Requirements, other.Requirements)
        && global::Hyperfluid.Equality.Equal(Withdrawn, other.Withdrawn)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Changed));
        hash.Add(global::Hyperfluid.Equality.Hash(Database));
        hash.Add(global::Hyperfluid.Equality.Hash(Described));
        hash.Add(global::Hyperfluid.Equality.Hash(Fixed));
        hash.Add(global::Hyperfluid.Equality.Hash(ForUsers));
        hash.Add(global::Hyperfluid.Equality.Hash(Migrations));
        hash.Add(global::Hyperfluid.Equality.Hash(New));
        hash.Add(global::Hyperfluid.Equality.Hash(Requirements));
        hash.Add(global::Hyperfluid.Equality.Hash(Withdrawn));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
