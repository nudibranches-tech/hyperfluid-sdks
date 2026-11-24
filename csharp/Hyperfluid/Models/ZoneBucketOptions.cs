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
/// What the create page may offer on a bucket of one zone, decided by the
/// same gates as the REST create and the bucket doors.
/// </summary>
public sealed partial record ZoneBucketOptions
{
    /// <summary>The <c>encryption_at_rest</c> property.</summary>
    [JsonPropertyName("encryption_at_rest")]
    public required EncryptionAtRest EncryptionAtRest { get; init; }

    /// <summary>The <c>lifecycle</c> property.</summary>
    [JsonPropertyName("lifecycle")]
    public required OptionAvailability Lifecycle { get; init; }

    /// <summary>
    /// Transition targets the zone offers: its reported storage classes minus
    /// <c>STANDARD</c>. Empty: the editor hides transitions.
    /// </summary>
    [JsonPropertyName("lifecycle_transition_classes")]
    public required IReadOnlyList<string> LifecycleTransitionClasses { get; init; }

    /// <summary>The <c>object_lock</c> property.</summary>
    [JsonPropertyName("object_lock")]
    public required OptionAvailability ObjectLock { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required OptionAvailability Tags { get; init; }

    /// <summary>The <c>versioning</c> property.</summary>
    [JsonPropertyName("versioning")]
    public required OptionAvailability Versioning { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ZoneBucketOptions? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EncryptionAtRest, other.EncryptionAtRest)
        && global::Hyperfluid.Equality.Equal(Lifecycle, other.Lifecycle)
        && global::Hyperfluid.Equality.Equal(LifecycleTransitionClasses, other.LifecycleTransitionClasses)
        && global::Hyperfluid.Equality.Equal(ObjectLock, other.ObjectLock)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Versioning, other.Versioning)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EncryptionAtRest));
        hash.Add(global::Hyperfluid.Equality.Hash(Lifecycle));
        hash.Add(global::Hyperfluid.Equality.Hash(LifecycleTransitionClasses));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectLock));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Versioning));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
