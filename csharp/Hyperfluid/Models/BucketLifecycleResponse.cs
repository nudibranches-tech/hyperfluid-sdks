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
/// A bucket's lifecycle rules, the platform's own abort rule hidden.
/// </summary>
public sealed partial record BucketLifecycleResponse
{
    /// <summary>
    /// Whether the rules can be changed on this bucket.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>
    /// The backend does not hold <c>rules</c> yet: they are being applied, or
    /// the storage refused them.
    /// </summary>
    [JsonPropertyName("pending")]
    public required bool Pending { get; init; }

    /// <summary>
    /// Hyperfluid aborts unfinished uploads after this many days on every
    /// bucket; a user rule cannot ask for longer.
    /// </summary>
    [JsonPropertyName("platform_abort_incomplete_multipart_days")]
    public required int PlatformAbortIncompleteMultipartDays { get; init; }

    /// <summary>
    /// The rules asked for, when Hyperfluid manages the bucket's lifecycle:
    /// held by the backend, still being applied, or refused (<c>pending</c> says
    /// whether the backend holds them; the bucket's <c>config_applied</c> tells a
    /// refusal). On a bucket whose rules were set outside Hyperfluid, the
    /// rules the backend holds.
    /// </summary>
    [JsonPropertyName("rules")]
    public required IReadOnlyList<LifecycleRuleInput> Rules { get; init; }

    /// <summary>
    /// The storage classes a transition may name on the bucket's zone.
    /// Empty: the zone offers no transition.
    /// </summary>
    [JsonPropertyName("transition_classes")]
    public required IReadOnlyList<string> TransitionClasses { get; init; }

    /// <summary>
    /// The minimum object size a transition applies to, fixed by the
    /// platform.
    /// </summary>
    [JsonPropertyName("transition_minimum_object_size")]
    public required string TransitionMinimumObjectSize { get; init; }

    /// <summary>The <c>unavailable_reason</c> property.</summary>
    [JsonPropertyName("unavailable_reason")]
    public BucketOptionUnavailable? UnavailableReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketLifecycleResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(Pending, other.Pending)
        && global::Hyperfluid.Equality.Equal(
            PlatformAbortIncompleteMultipartDays,
            other.PlatformAbortIncompleteMultipartDays
        )
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(TransitionClasses, other.TransitionClasses)
        && global::Hyperfluid.Equality.Equal(TransitionMinimumObjectSize, other.TransitionMinimumObjectSize)
        && global::Hyperfluid.Equality.Equal(UnavailableReason, other.UnavailableReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(Pending));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformAbortIncompleteMultipartDays));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(TransitionClasses));
        hash.Add(global::Hyperfluid.Equality.Hash(TransitionMinimumObjectSize));
        hash.Add(global::Hyperfluid.Equality.Hash(UnavailableReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
