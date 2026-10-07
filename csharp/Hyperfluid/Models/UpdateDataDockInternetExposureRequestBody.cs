// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateDataDockInternetExposureRequestBody</c> object.</summary>
public sealed partial record UpdateDataDockInternetExposureRequestBody
{
    /// <summary>
    /// <c>false</c> prunes the public Trino Ingress: the URL the console and
    /// <c>hfctl data-docks connect</c> hand out is cleared on the operator's next
    /// reconcile, and native clients (JDBC, DBeaver, the Trino CLI) can no
    /// longer reach the coordinator from outside the cluster — Bifrost and every
    /// in-cluster consumer are unaffected, they use the Service address. <c>true</c>
    /// restores it.
    /// </summary>
    [JsonPropertyName("expose_to_internet")]
    public required bool ExposeToInternet { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateDataDockInternetExposureRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
