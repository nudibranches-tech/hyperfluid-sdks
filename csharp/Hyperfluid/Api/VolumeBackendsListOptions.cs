// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="VolumeBackendsApi.ListAsync"/>.</summary>
public sealed record VolumeBackendsListOptions
{
    /// <summary>
    /// Harbor id. Absent: every backend granted to the organization, each
    /// with the harbors its grant restricts it to.
    /// </summary>
    public Guid? Harbor { get; init; }

    /// <summary>
    /// Keep only the backends whose declared modes serve this product, and
    /// report its default. Absent: no mode filter and no default.
    /// </summary>
    public VolumeProduct? Product { get; init; }
}
