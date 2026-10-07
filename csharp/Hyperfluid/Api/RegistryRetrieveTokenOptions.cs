// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="RegistryApi.RetrieveTokenAsync"/>.</summary>
public sealed record RegistryRetrieveTokenOptions
{
    /// <summary>
    /// The registry's advertised service name (echoed into the JWT <c>aud</c>).
    /// </summary>
    public string? Service { get; init; }

    /// <summary>
    /// Requested scope. Docker repeats <c>scope</c> once per requested repository;
    /// the handler collects **all** occurrences (this doc shows one).
    /// </summary>
    public string? Scope { get; init; }

    /// <summary>
    /// Docker requests a refreshable token. v1 mints short-lived tokens only.
    /// </summary>
    public bool? OfflineToken { get; init; }
}
