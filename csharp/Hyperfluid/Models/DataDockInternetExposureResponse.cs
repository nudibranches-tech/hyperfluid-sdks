// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DataDockInternetExposureResponse</c> object.</summary>
public sealed partial record DataDockInternetExposureResponse
{
    /// <summary>
    /// What the operator resolves that to — the REQUESTED state. An unset toggle
    /// resolves to <c>true</c>, so every Data Dock created before the toggle existed
    /// stays public. Never render a security claim off this alone: it says what
    /// was asked for, not what exists.
    /// </summary>
    [JsonPropertyName("desired_exposed")]
    public required bool DesiredExposed { get; init; }

    /// <summary>
    /// <c>DataDockStatus.exposed_to_internet</c>: what the operator's last successful
    /// reconcile actually left in place. <c>null</c> on a dock that has not
    /// reconciled since the field was introduced.
    /// </summary>
    [JsonPropertyName("enforced_exposed")]
    public bool? EnforcedExposed { get; init; }

    /// <summary>
    /// The spec value as written: <c>null</c> when the toggle was never set.
    /// Distinguishing "never set" from "set to true" is what lets the operator
    /// keep a resolved default out of the spec.
    /// </summary>
    [JsonPropertyName("expose_to_internet")]
    public bool? ExposeToInternet { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required InternetExposureState State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockInternetExposureResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DesiredExposed, other.DesiredExposed)
        && global::Hyperfluid.Equality.Equal(EnforcedExposed, other.EnforcedExposed)
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DesiredExposed));
        hash.Add(global::Hyperfluid.Equality.Hash(EnforcedExposed));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
