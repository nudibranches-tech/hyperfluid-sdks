// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="YggdrasilBuildsApi.RetrieveRenderAsync"/>.</summary>
public sealed record YggdrasilBuildsRetrieveRenderOptions
{
    /// <summary>
    /// The render's DOM hash: a new capture of the same Build is a new URL, so each is cached for
    /// good. Not read.
    /// </summary>
    public string? V { get; init; }
}
