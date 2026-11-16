// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsScmCredentialApi.CheckHealthAsync"/>.</summary>
public sealed record DevWorkstationsScmCredentialCheckHealthOptions
{
    /// <summary>
    /// Bypass the 60 s cache and ask the forge and the pod again. At most once
    /// per 10 s per workstation; inside that window the cached answer is
    /// returned.
    /// </summary>
    public bool? Refresh { get; init; }
}
