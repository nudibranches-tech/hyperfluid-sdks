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
/// One thing the environment still needs before an app goes from a need to a running build.
/// </summary>
public sealed partial record ReadinessItem
{
    /// <summary>
    /// Starting is pointless while it holds: no app could be built.
    /// </summary>
    [JsonPropertyName("blocking")]
    public required bool Blocking { get; init; }

    /// <summary>
    /// The caller may fix it themselves, at <c>fix</c>. Otherwise they ask an administrator.
    /// </summary>
    [JsonPropertyName("can_fix")]
    public required bool CanFix { get; init; }

    /// <summary>
    /// When the model was last checked, for a model item.
    /// </summary>
    [JsonPropertyName("checked_at")]
    public DateTimeOffset? CheckedAt { get; init; }

    /// <summary>
    /// <c>model_not_configured</c>, <c>model_auth_failed</c>, <c>model_secret_missing</c>, <c>model_not_ready</c>,
    /// <c>model_unsupported</c>, <c>model_unchecked</c>, <c>forge_missing</c>, <c>forge_unchecked</c>,
    /// <c>workstation_permission_missing</c>, <c>runner_permission_missing</c>, <c>rights_unchecked</c>,
    /// <c>unavailable</c>…
    /// </summary>
    [JsonPropertyName("code")]
    public required string Code { get; init; }

    /// <summary>The <c>fix</c> property.</summary>
    [JsonPropertyName("fix")]
    public ReadinessFix? Fix { get; init; }

    /// <summary>
    /// The plain sentence, in English: the console says its own, by code.
    /// </summary>
    [JsonPropertyName("text")]
    public required string Text { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ReadinessItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Blocking, other.Blocking)
        && global::Hyperfluid.Equality.Equal(CanFix, other.CanFix)
        && global::Hyperfluid.Equality.Equal(CheckedAt, other.CheckedAt)
        && global::Hyperfluid.Equality.Equal(Code, other.Code)
        && global::Hyperfluid.Equality.Equal(Fix, other.Fix)
        && global::Hyperfluid.Equality.Equal(Text, other.Text)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Blocking));
        hash.Add(global::Hyperfluid.Equality.Hash(CanFix));
        hash.Add(global::Hyperfluid.Equality.Hash(CheckedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Code));
        hash.Add(global::Hyperfluid.Equality.Hash(Fix));
        hash.Add(global::Hyperfluid.Equality.Hash(Text));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
